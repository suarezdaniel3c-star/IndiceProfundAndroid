package com.profund.calculator.domain

enum class JointGlobalRiskLevel(
    val label: String,
    val guidance: String
) {
    LOW(
        label = "Riesgo conjunto bajo",
        guidance = "Seguimiento programado habitual, promoción de autonomía y prevención de descompensaciones."
    ),
    MODERATE(
        label = "Riesgo conjunto moderado",
        guidance = "Coordinar Atención Primaria y Medicina Interna; reforzar conciliación terapéutica y soporte nutricional/funcional."
    ),
    HIGH(
        label = "Riesgo conjunto alto",
        guidance = "Priorizar Valoración Geriátrica Integral (VGI) / gestión de casos y plan de cuidados multidisciplinar."
    ),
    CRITICAL(
        label = "Riesgo conjunto muy alto / crítico",
        guidance = "Alta vulnerabilidad multidimensional: priorizar adecuación terapéutica, enfoque paliativo si procede y apoyo intensivo al entorno."
    )
}

enum class AxisRiskTier(val label: String) {
    LOW("Bajo"),
    MODERATE("Moderado"),
    HIGH("Alto")
}

data class CategoryMorbimortalityFinding(
    val category: PluripathologyCategory,
    val riskHighlight: String,
    val action: String
)

data class JointMorbimortalityResult(
    val globalLevel: JointGlobalRiskLevel,
    val compositePoints: Int,
    val evaluatedDimensionsCount: Int,
    val mortalityTier: AxisRiskTier,
    val mortalitySummary: String,
    val readmissionMorbidityTier: AxisRiskTier,
    val readmissionMorbiditySummary: String,
    val functionalDependenceTier: AxisRiskTier,
    val functionalDependenceSummary: String,
    val categoryFindings: List<CategoryMorbimortalityFinding>,
    val categorySynergies: List<String>,
    val activeDrivers: List<String>,
    val evidenceBasedPlan: List<String>
)

object JointMorbimortalityCalculator {

    fun calculate(
        profundResult: ProfundResult,
        paliarResult: PaliarResult?,
        charlsonResult: CharlsonResult?,
        appliedBarthelScore: Int?,
        lawtonResult: LawtonResult?,
        profunctionResult: ProfunctionResult?,
        cfsResult: ClinicalFrailtyResult?,
        pfeifferResult: PfeifferResult?,
        mmseResult: MmseResult?,
        yesavageResult: YesavageResult?,
        gijonResult: GijonResult?,
        zaritResult: ZaritResult?,
        mnaSfResult: MnaSfResult?,
        bradenResult: BradenResult?
    ): JointMorbimortalityResult {
        val assessment = profundResult.pluripathologyAssessment
        val selectedCats = assessment?.selectedCategories.orEmpty()

        val hasNutritionAlert = mnaSfResult?.isAlert == true
        val hasFrailtyAlert = cfsResult?.isAlert == true
        val hasBarthelAlert = (appliedBarthelScore != null && BarthelCalculator.meetsProfundThreshold(appliedBarthelScore)) ||
            (ProfundCriterion.BARTHEL_UNDER_60 in profundResult.selectedCriteria)
        val hasProfunctionAlert = profunctionResult?.riskLevel?.isAlert == true
        val hasLawtonAlert = lawtonResult?.isAlert == true
        val hasCognitiveAlert = (pfeifferResult?.isAlert == true) ||
            (mmseResult?.isAlert == true) ||
            (ProfundCriterion.DEMENTIA in profundResult.selectedCriteria)
        val hasDepressionAlert = yesavageResult?.isAlert == true
        val hasSocialAlert = gijonResult?.isAlert == true
        val hasCaregiverAlert = zaritResult?.isAlert == true
        val hasBradenAlert = bradenResult?.isAlert == true

        // 1. Eje Mortalidad Conjunta (PROFUND + PALIAR + Charlson + Modificadores validados)
        var mortalityPoints = when (profundResult.riskLevel) {
            RiskLevel.LOW -> 0
            RiskLevel.LOW_INTERMEDIATE -> 1
            RiskLevel.INTERMEDIATE_HIGH -> 3
            RiskLevel.HIGH -> 5
        }
        if (paliarResult?.riskLevel?.isAlert == true) mortalityPoints += 3
        if (charlsonResult?.isAlert == true) mortalityPoints += 1
        if (hasNutritionAlert) mortalityPoints += 2 // Moretti et al.: PROFUND+VGS AUC 0.788
        if (hasFrailtyAlert) mortalityPoints += 2   // Bruno 2023, metaanalisis IPD: CFS >= 5
        if (hasDepressionAlert) mortalityPoints += 1 // GDS-15 >= 5: HR 1.20 (Li 2026); depresion en HTA: HR 1.32 (Fang 2025)
        if (PluripathologyCategory.CATEGORY_G in selectedCats) mortalityPoints += 1

        val mortalityTier = when {
            mortalityPoints >= 5 -> AxisRiskTier.HIGH
            mortalityPoints >= 2 -> AxisRiskTier.MODERATE
            else -> AxisRiskTier.LOW
        }

        val mortalityDetails = buildList {
            add("PROFUND ${profundResult.totalScore}/30 (${profundResult.estimatedMortality})")
            paliarResult?.let { add("PALIAR ${it.formattedScore}/21 (${it.riskLevel.sixMonthMortality})") }
            charlsonResult?.let { add("Charlson ${it.totalScore} pts (sup. 10a ${it.estimatedTenYearSurvivalPercent}%)") }
            if (hasNutritionAlert) add("MNA-SF alerta (↑ riesgo combinado con PROFUND)")
            if (hasFrailtyAlert) add("CFS ${cfsResult?.level?.score}/9 (fragilidad clínica)")
            if (hasDepressionAlert) add("Yesavage ${yesavageResult?.score}/15 (↑ mortalidad)")
        }

        // 2. Eje Morbilidad / Reingreso y Complicaciones (Ollero A/C/B + ingresos + Gijon + Braden + MNA)
        var morbidityPoints = 0
        if (PluripathologyCategory.CATEGORY_A in selectedCats) morbidityPoints += 2
        if (PluripathologyCategory.CATEGORY_C in selectedCats) morbidityPoints += 2
        if (PluripathologyCategory.CATEGORY_B in selectedCats) morbidityPoints += 1
        if (PluripathologyCategory.CATEGORY_D in selectedCats) morbidityPoints += 1
        if (ProfundCriterion.FOUR_OR_MORE_ADMISSIONS in profundResult.selectedCriteria) morbidityPoints += 2
        if (ProfundCriterion.SEVERE_DYSPNEA in profundResult.selectedCriteria) morbidityPoints += 1
        if (ProfundCriterion.DELIRIUM_LAST_ADMISSION in profundResult.selectedCriteria) morbidityPoints += 1
        if (hasSocialAlert) morbidityPoints += 2
        if (hasBradenAlert) morbidityPoints += 2
        if (hasNutritionAlert) morbidityPoints += 1
        if ((assessment?.detectedSynergies?.size ?: 0) >= 1) morbidityPoints += 1

        val readmissionMorbidityTier = when {
            morbidityPoints >= 5 -> AxisRiskTier.HIGH
            morbidityPoints >= 2 -> AxisRiskTier.MODERATE
            else -> AxisRiskTier.LOW
        }

        val morbidityDetails = buildList {
            if (selectedCats.isNotEmpty()) add("Categorías ${assessment?.formattedCodes}")
            if (ProfundCriterion.FOUR_OR_MORE_ADMISSIONS in profundResult.selectedCriteria) add("≥ 4 ingresos/12m")
            if (hasSocialAlert) add("Gijón ${gijonResult?.totalScore}/25 (reingreso 30–90d)")
            if (hasBradenAlert) add("Braden ${bradenResult?.totalScore}/23 (riesgo UPP)")
            if (hasNutritionAlert) add("MNA-SF ${mnaSfResult?.totalScore}/14 (desnutrición/riesgo)")
            if (isEmpty()) add("Sin marcadores de alto reingreso o complicación registrados")
        }

        // 3. Eje Deterioro Funcional, Dependencia e Institucionalización
        var functionalPoints = 0
        if (hasBarthelAlert) functionalPoints += 2
        if (hasProfunctionAlert) functionalPoints += 3
        if (hasLawtonAlert) functionalPoints += 1
        if (hasFrailtyAlert) functionalPoints += 2
        if (hasCognitiveAlert) functionalPoints += 2
        if (hasCaregiverAlert) functionalPoints += 2
        if (PluripathologyCategory.CATEGORY_E in selectedCats) functionalPoints += 1
        if (PluripathologyCategory.CATEGORY_H in selectedCats) functionalPoints += 1

        val functionalDependenceTier = when {
            functionalPoints >= 5 -> AxisRiskTier.HIGH
            functionalPoints >= 2 -> AxisRiskTier.MODERATE
            else -> AxisRiskTier.LOW
        }

        val functionalDetails = buildList {
            if (hasBarthelAlert) add(appliedBarthelScore?.let { "Barthel $it/100" } ?: "Barthel < 60")
            profunctionResult?.let { add("PROFUNCTION ${it.totalScore}/7 (${it.riskLevel.declineProbability})") }
            if (hasLawtonAlert) add("Lawton ${lawtonResult?.totalScore}/8")
            if (hasFrailtyAlert) add("CFS ${cfsResult?.level?.score}/9")
            if (hasCognitiveAlert) add("Compromiso cognitivo")
            if (hasCaregiverAlert) add("Zarit ${zaritResult?.totalScore}/35 (claudicación)")
            if (isEmpty()) add("Sin marcadores de deterioro funcional o claudicación activos")
        }

        // Evaluar cobertura multidimensional (A-H + 4 dimensiones)
        val hasPrognosisEval = true
        val hasFunctionEval = (appliedBarthelScore != null) || (lawtonResult != null) || (profunctionResult != null) || (cfsResult != null)
        val hasCognitiveEval = (pfeifferResult != null) || (mmseResult != null) || (yesavageResult != null)
        val hasCareSocialEval = (gijonResult != null) || (zaritResult != null) || (mnaSfResult != null) || (bradenResult != null)
        val evaluatedDimensionsCount = listOf(
            assessment != null && assessment.selectedCategories.isNotEmpty(),
            hasPrognosisEval,
            hasFunctionEval,
            hasCognitiveEval,
            hasCareSocialEval
        ).count { it }

        val compositePoints = mortalityPoints + morbidityPoints + functionalPoints
        val globalLevel = when {
            compositePoints >= 14 || (mortalityTier == AxisRiskTier.HIGH && functionalDependenceTier == AxisRiskTier.HIGH) ->
                JointGlobalRiskLevel.CRITICAL
            compositePoints >= 8 || mortalityTier == AxisRiskTier.HIGH ||
                (readmissionMorbidityTier == AxisRiskTier.HIGH && functionalDependenceTier == AxisRiskTier.HIGH) ->
                JointGlobalRiskLevel.HIGH
            compositePoints >= 3 ->
                JointGlobalRiskLevel.MODERATE
            else ->
                JointGlobalRiskLevel.LOW
        }

        val categoryFindings = PluripathologyCategory.entries
            .filter { it in selectedCats }
            .map { cat ->
                CategoryMorbimortalityFinding(
                    category = cat,
                    riskHighlight = "${cat.morbidityProfile} ${cat.mortalityProfile}",
                    action = cat.recommendedAction
                )
            }

        val activeDrivers = buildList {
            if (profundResult.isHighRiskAlert) add("PROFUND ≥ 7 pts (${profundResult.totalScore}/30)")
            if (paliarResult?.riskLevel?.isAlert == true) add("PALIAR ≥ 7,5 pts (${paliarResult.formattedScore}/21)")
            if (charlsonResult?.isAlert == true) add("Charlson ≥ 5 pts (${charlsonResult.totalScore})")
            if (hasProfunctionAlert) add("PROFUNCTION ≥ 4 pts (${profunctionResult?.totalScore}/7)")
            if (hasBarthelAlert) add("Barthel < 60 pts")
            if (hasFrailtyAlert) add("CFS ≥ 5 (${cfsResult?.level?.score}/9)")
            if (hasLawtonAlert) add("Lawton-Brody alterado (${lawtonResult?.totalScore}/8)")
            if (hasCognitiveAlert) add("Cribado cognitivo/demencia positivo")
            if (hasDepressionAlert) add("Yesavage GDS-15 ≥ 5 (${yesavageResult?.score}/15)")
            if (hasNutritionAlert) add("MNA-SF ≤ 11 (${mnaSfResult?.totalScore}/14)")
            if (hasSocialAlert) add("Gijón ≥ 10 (${gijonResult?.totalScore}/25)")
            if (hasCaregiverAlert) add("Zarit ≥ 17 (${zaritResult?.totalScore}/35)")
            if (hasBradenAlert) add("Braden ≤ 16 (${bradenResult?.totalScore}/23)")
            if ((assessment?.categoryCount ?: 0) >= 2) add("${assessment?.categoryCount} categorías Ollero (${assessment?.formattedCodes})")
        }

        val plan = buildList {
            if (globalLevel == JointGlobalRiskLevel.HIGH || globalLevel == JointGlobalRiskLevel.CRITICAL) {
                add("Valoración Geriátrica Integral (VGI): revisión Cochrane (29 ECA, N=13.766) muestra mayor supervivencia en domicilio a 3–12 m (RR 1,06) y menor institucionalización.")
            }
            if (PluripathologyCategory.CATEGORY_A in selectedCats || PluripathologyCategory.CATEGORY_C in selectedCats) {
                add("Seguimiento estructurado multidisciplinar post-alta tipo UMIPIC; en IC se asoció a menos reingresos y mortalidad a 1 año (registro RICA).")
            }
            if (hasNutritionAlert) {
                add("Intervención nutricional precoz (VGS/MNA completa + soporte calórico-proteico): combinar VGS con PROFUND mejora la predicción de mortalidad (AUC 0,788).")
            }
            if (hasBradenAlert) {
                add("Protocolo preventivo de úlceras por presión (cambios posturales, superficies especiales y protección de piel).")
            }
            if (hasSocialAlert || hasCaregiverAlert) {
                add("Trabajo social y programa psicoeducativo/apoyo multicomponente para prevenir claudicación del cuidador e institucionalización.")
            }
            if (paliarResult?.riskLevel?.isAlert == true || PluripathologyCategory.CATEGORY_G in selectedCats || profundResult.riskLevel == RiskLevel.HIGH) {
                add("Evaluar necesidades paliativas, adecuación del esfuerzo terapéutico, desprescripción y planificación anticipada de decisiones.")
            }
            if (isEmpty()) {
                add("Continuar seguimiento en Atención Primaria con revisión periódica de funcionalidad, medicación y estado nutricional.")
            }
        }

        return JointMorbimortalityResult(
            globalLevel = globalLevel,
            compositePoints = compositePoints,
            evaluatedDimensionsCount = evaluatedDimensionsCount,
            mortalityTier = mortalityTier,
            mortalitySummary = mortalityDetails.joinToString(" · "),
            readmissionMorbidityTier = readmissionMorbidityTier,
            readmissionMorbiditySummary = morbidityDetails.joinToString(" · "),
            functionalDependenceTier = functionalDependenceTier,
            functionalDependenceSummary = functionalDetails.joinToString(" · "),
            categoryFindings = categoryFindings,
            categorySynergies = assessment?.detectedSynergies.orEmpty(),
            activeDrivers = activeDrivers,
            evidenceBasedPlan = plan
        )
    }
}

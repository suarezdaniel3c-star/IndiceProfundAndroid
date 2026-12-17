package com.profund.calculator.domain

object MultidimensionalSummaryFormatter {

    fun formatFullClinicalSummary(
        profundResult: ProfundResult,
        scaleSummaries: List<ScaleStatusSummary>,
        jointMorbimortality: JointMorbimortalityResult? = null
    ): String {
        val sb = StringBuilder()
        sb.appendLine("HIPP — VALORACIÓN MULTIDIMENSIONAL DEL PACIENTE PLURIPATOLÓGICO (Anónimo)")
        sb.appendLine("Momento / ámbito: ${profundResult.setting.fullLabel}")
        sb.appendLine()
        sb.appendLine(ProfundCalculator.formatAnonymousClinicalSummary(profundResult))

        if (scaleSummaries.isNotEmpty()) {
            sb.appendLine()
            sb.appendLine("ESCALAS COMPLEMENTARIAS EVALUADAS:")
            scaleSummaries.forEach { summary ->
                val alertTag = if (summary.isAlert) " [ALERTA]" else ""
                sb.appendLine("- ${summary.scaleId.title}: ${summary.scoreText} — ${summary.interpretation}$alertTag")
            }
        }

        if (jointMorbimortality != null) {
            sb.appendLine()
            sb.appendLine("CÁLCULO CONJUNTO DE MORBIMORTALIDAD (CATEGORÍAS A–H + ESCALAS):")
            sb.appendLine("- Nivel global integrado: ${jointMorbimortality.globalLevel.label} (ejes evaluados: ${jointMorbimortality.evaluatedDimensionsCount}/5)")
            sb.appendLine("- Mortalidad conjunta [${jointMorbimortality.mortalityTier.label}]: ${jointMorbimortality.mortalitySummary}")
            sb.appendLine("- Morbilidad y reingresos [${jointMorbimortality.readmissionMorbidityTier.label}]: ${jointMorbimortality.readmissionMorbiditySummary}")
            sb.appendLine("- Deterioro funcional / cuidados [${jointMorbimortality.functionalDependenceTier.label}]: ${jointMorbimortality.functionalDependenceSummary}")

            if (jointMorbimortality.categoryFindings.isNotEmpty()) {
                sb.appendLine("- Morbimortalidad por categoría Ollero:")
                jointMorbimortality.categoryFindings.forEach { finding ->
                    sb.appendLine("  * Cat. ${finding.category.code} (${finding.category.title}): ${finding.riskHighlight}")
                }
            }
            if (jointMorbimortality.categorySynergies.isNotEmpty()) {
                sb.appendLine("- Sinergias clínicas detectadas:")
                jointMorbimortality.categorySynergies.forEach { sb.appendLine("  * $it") }
            }
        }

        val activeAlerts = buildList {
            if (profundResult.isHighRiskAlert) {
                add("PROFUND ${profundResult.totalScore}/30 (≥ 7 pts)")
            }
            scaleSummaries.filter { it.isAlert }.forEach {
                add("${it.scaleId.title}: ${it.scoreText}")
            }
        }

        if (activeAlerts.isNotEmpty()) {
            sb.appendLine()
            sb.appendLine("ALERTAS CLÍNICAS ACTIVAS:")
            activeAlerts.forEach { sb.appendLine("  ! $it") }
        }

        return sb.toString().trim()
    }
}

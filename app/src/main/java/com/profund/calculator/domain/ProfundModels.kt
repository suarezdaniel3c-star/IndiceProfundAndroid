package com.profund.calculator.domain

enum class CareSetting(
    val shortLabel: String,
    val fullLabel: String,
    val horizonLabel: String,
    val clinicalFocus: String
) {
    HOSPITAL_ADMISSION(
        shortLabel = "Ingreso",
        fullLabel = "Ingreso a internación",
        horizonLabel = "Mortalidad estimada a 12 meses (referencia hospitalaria)",
        clinicalFocus = "Priorizar: Criterios A–H, PROFUND (Barthel basal 2 semanas previas), Pfeiffer, MNA-SF, Gijón y Braden."
    ),
    INPATIENT(
        shortLabel = "Internado",
        fullLabel = "Paciente internado",
        horizonLabel = "Mortalidad estimada a 12 meses (referencia hospitalaria)",
        clinicalFocus = "Priorizar: Delirium, Braden (UPP), MNA-SF/VGS, PALIAR (si crónico no oncológico avanzado) y PROFUNCTION."
    ),
    HOSPITAL_DISCHARGE(
        shortLabel = "Alta",
        fullLabel = "Alta hospitalaria",
        horizonLabel = "Mortalidad estimada a 12 meses (alta hospitalaria)",
        clinicalFocus = "Priorizar: PROFUND al alta, PROFUNCTION (deterioro funcional a 12 m), Lawton y Brody, Gijón y Zarit."
    ),
    PRIMARY_CARE(
        shortLabel = "Ambulatorio",
        fullLabel = "Ambulatorio / Atención Primaria",
        horizonLabel = "Mortalidad estimada a 24 meses (Atención Primaria)",
        clinicalFocus = "Priorizar: PROFUND (con nota de calibración), Charlson, Lawton y Brody, CFS, Pfeiffer, Yesavage y Zarit."
    )
}

enum class RiskLevel(
    val label: String,
    val scoreRangeLabel: String,
    val hospitalOneYearMortality: String,
    val primaryCareTwoYearMortality: String,
    val clinicalGuidance: String
) {
    LOW(
        label = "Riesgo bajo",
        scoreRangeLabel = "0–2 pts",
        hospitalOneYearMortality = "12,1% – 14,6%",
        primaryCareTwoYearMortality = "8,5% – 11,0%",
        clinicalGuidance = "Seguimiento habitual, optimización de enfermedades crónicas y prevención del deterioro funcional."
    ),
    LOW_INTERMEDIATE(
        label = "Riesgo bajo–intermedio",
        scoreRangeLabel = "3–6 pts",
        hospitalOneYearMortality = "21,5% – 31,5%",
        primaryCareTwoYearMortality = "18,0% – 21,6%",
        clinicalGuidance = "Reforzar plan de cuidados compartidos, conciliación terapéutica y monitoreo de reingresos."
    ),
    INTERMEDIATE_HIGH(
        label = "Riesgo intermedio–alto",
        scoreRangeLabel = "7–10 pts",
        hospitalOneYearMortality = "45,0% – 50,0%",
        primaryCareTwoYearMortality = "26,8% – 29,5%",
        clinicalGuidance = "Priorizar valoración geriátrica/integral, soporte al cuidador y revisión de objetivos terapéuticos."
    ),
    HIGH(
        label = "Riesgo alto",
        scoreRangeLabel = "11–30 pts",
        hospitalOneYearMortality = "61,3% – 68,0%",
        primaryCareTwoYearMortality = "41,8% – 43,7%",
        clinicalGuidance = "Considerar enfoque paliativo, planificación anticipada de cuidados y desprescripción razonada."
    )
}

enum class ProfundCriterion(
    val title: String,
    val dimension: String,
    val points: Int,
    val clinicalDefinition: String
) {
    AGE_85_OR_OLDER(
        title = "Edad de 85 años o más",
        dimension = "Demográfica",
        points = 3,
        clinicalDefinition = "Paciente con 85 o más años cumplidos al momento de la evaluación."
    ),
    ACTIVE_NEOPLASIA(
        title = "Neoplasia activa",
        dimension = "Clínica",
        points = 6,
        clinicalDefinition = "Neoplasia sólida o hematológica activa sin intención curativa (enfermedad metastásica, irresecable o con tratamiento paliativo/sintomático)."
    ),
    DEMENTIA(
        title = "Demencia",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "Diagnóstico clínico establecido de demencia (Alzheimer, vascular, cuerpos de Lewy u otras) con repercusión funcional previa al episodio agudo."
    ),
    SEVERE_DYSPNEA(
        title = "Disnea NYHA III–IV y/o mMRC 3–4",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "NYHA III: disnea ante esfuerzos menores a los habituales. NYHA IV: disnea en reposo. mMRC 3: obliga a detenerse tras caminar ~100 metros o pocos minutos en llano. mMRC 4: impide salir de casa o aparece al vestirse."
    ),
    DELIRIUM_LAST_ADMISSION(
        title = "Delirium en el último ingreso",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "Episodio de síndrome confusional agudo (criterios DSM o escala CAM positiva) documentado durante la internación actual o la más reciente."
    ),
    HEMOGLOBIN_UNDER_10(
        title = "Hemoglobina menor a 10 g/dL",
        dimension = "Analítica",
        points = 3,
        clinicalDefinition = "Valor de hemoglobina basal o al alta inferior a 10,0 g/dL en el laboratorio más reciente representativo del estado del paciente."
    ),
    BARTHEL_UNDER_60(
        title = "Índice de Barthel basal menor a 60",
        dimension = "Funcional",
        points = 4,
        clinicalDefinition = "Dependencia funcional basal moderada-severa o total (puntaje de 0 a 55 sobre 100) evaluada idealmente 2 semanas antes del cuadro agudo o en situación clínica estable. Puedes calcularlo desde el botón integrado."
    ),
    NO_CAREGIVER_OR_NON_SPOUSE(
        title = "Sin cuidador o cuidador distinto al cónyuge",
        dimension = "Sociofamiliar",
        points = 2,
        clinicalDefinition = "El paciente carece de cuidador principal identificado o el cuidador principal no es su cónyuge/pareja (por ejemplo: hijos, otros familiares, cuidador contratado o residencia)."
    ),
    FOUR_OR_MORE_ADMISSIONS(
        title = "4 o más ingresos en los últimos 12 meses",
        dimension = "Asistencial",
        points = 3,
        clinicalDefinition = "Cuatro o más hospitalizaciones no programadas (excluyendo visitas breves sin internación) durante el año previo a la valoración."
    )
}

data class ProfundResult(
    val totalScore: Int,
    val riskLevel: RiskLevel,
    val setting: CareSetting,
    val selectedCriteria: Set<ProfundCriterion>,
    val computedBarthelScore: Int? = null,
    val pluripathologyAssessment: PluripathologyAssessment? = null
) {
    val estimatedMortality: String
        get() = when (setting) {
            CareSetting.PRIMARY_CARE -> riskLevel.primaryCareTwoYearMortality
            CareSetting.HOSPITAL_ADMISSION,
            CareSetting.INPATIENT,
            CareSetting.HOSPITAL_DISCHARGE -> riskLevel.hospitalOneYearMortality
        }

    val isHighRiskAlert: Boolean
        get() = totalScore >= 7
}

data class ClinicalReference(
    val title: String,
    val citation: String
)

data class OutcomeEvidenceItem(
    val scaleOrDomain: String,
    val studyTypeBadge: String,
    val outcome: String,
    val metricsSummary: String,
    val citation: String
)

object ProfundEvidence {
    val outcomeStudies = listOf(
        OutcomeEvidenceItem(
            scaleOrDomain = "Valoración Geriátrica Integral (VGI / Cuidado Multidimensional)",
            studyTypeBadge = "Revisión Sistemática Cochrane (29 ECA, N=13.766)",
            outcome = "Supervivencia en domicilio e institucionalización (3–12 meses)",
            metricsSummary = "Mayor probabilidad de seguir vivo y en domicilio (RR 1,06; IC 95%: 1,01–1,10; evidencia de alta certeza) y menor institucionalización; mortalidad global neutra (RR 1,00; IC 95%: 0,93–1,07).",
            citation = "Ellis G, Gardner M, Tsiachristas A, et al. Cochrane Database Syst Rev. 2017;(9):CD006211. doi:10.1002/14651858.CD006211.pub3."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PROFUND (Bernabeu-Wittel et al.)",
            studyTypeBadge = "Cohorte Prospectiva Multicéntrica (33 hospitales, N=1.632)",
            outcome = "Mortalidad global a 30d, 90d, 1 año y 4 años en pluripatológicos",
            metricsSummary = "12 meses: AUC 0,77 (derivación) y 0,70 (validación) vs Charlson 0,59. Validaciones post-alta: 30d AUC ~0,74; 90d AUC ~0,73; 4 años AUC 0,71 (IC 95%: 0,67–0,77). Registro PROFUND-IC (>7 pts): HR 1,84–2,26 (p<0,001).",
            citation = "Bernabeu-Wittel M, et al. Eur J Intern Med. 2011;22(3):311–317 (doi:10.1016/j.ejim.2010.11.012); Díez-Manglano J, et al. (validación a 4 años); Registro PROFUND-IC."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Cálculo Conjunto PROFUND + Valoración Nutricional (VGS / MNA-SF)",
            studyTypeBadge = "Cohorte Clínica / Registro Multicéntrico PROFUND-IC",
            outcome = "Mejora de discriminación pronóstica de mortalidad a 12 meses",
            metricsSummary = "PROFUND solo AUC 0,747 y VGS sola AUC 0,733; el modelo conjunto PROFUND + estado nutricional eleva la discriminación a AUC 0,788 (p=0,048). En MNA-SF ≤ 11 pts los metaanálisis reportan HR ~1,5 a >3,0 para mortalidad.",
            citation = "Moretti D, et al. Medicina (B Aires); Bernabeu-Wittel M / Registro PROFUND-IC (SEMI)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Categorías de Ollero A–H y Programa UMIPIC (RICA / PROFUND-IC)",
            studyTypeBadge = "Cohortes Multicéntricas y Programas Comparativos SEMI",
            outcome = "Reingresos hospitalarios y mortalidad por categoría de pluripatología",
            metricsSummary = "Prevalencia en cohorte PROFUND: Cat A (IC/CI ~77%–79%, principal causa de reingreso), Cat C (respiratoria ~45%–47%), Cat E (neurológica ~36%–40%), Cat G (neoplasia/anemia ~25%–26%, mayor mortalidad directa). El modelo multidisciplinar UMIPIC redujo reingresos por IC (~20% vs 32%) y mortalidad en los primeros 6 meses post-alta.",
            citation = "Ollero-Baturone M, et al. (PAI Pluripatológicos); Registros RICA y PROFUND-IC (SEMI)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PALIAR",
            studyTypeBadge = "Cohorte Prospectiva Multicéntrica (enfermedad crónica no oncológica)",
            outcome = "Mortalidad a 6 y 12 meses en crónicos no oncológicos avanzados",
            metricsSummary = "Mortalidad observada: 40,4% a 6 meses y 50,2% a 12 meses. Discriminación a 6 meses: AUC 0,734 (IC 95%: 0,665–0,803), superior al PROFUND en el horizonte semestral y comparable a 12 meses.",
            citation = "Bernabeu-Wittel M, Murcia-Zaragoza J, et al. J Pain Symptom Manage. 2014;47(3):551–565. doi:10.1016/j.jpainsymman.2013.04.011."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PROFUNCTION (y versión simplificada 0–7)",
            studyTypeBadge = "Cohorte Prospectiva Multicéntrica en Pluripatológicos",
            outcome = "Deterioro funcional grave (pérdida ≥ 20 pts en Barthel) a 12 meses",
            metricsSummary = "Identifica riesgo alto (≥ 4 pts: ≥ 46% de pérdida funcional a 12 meses). Discriminación de la versión simplificada 0–7: AUC 0,59 (derivación) y 0,56 (validación).",
            citation = "Bernabeu-Wittel M, Ollero-Baturone M, et al. Cohortes multicéntricas PROFUNCTION."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice de Charlson (ajustado por edad)",
            studyTypeBadge = "Revisiones Sistemáticas y Metaanálisis de Comorbilidad",
            outcome = "Mortalidad intrahospitalaria, a 1 año y supervivencia a 10 años",
            metricsSummary = "Discriminación habitual AUC 0,65–0,80 en cohortes médicas generales/agudas; en pluripatológicos complejos muestra menor AUC (0,59) frente al PROFUND al no incluir funcionalidad ni red de cuidados.",
            citation = "Charlson ME, et al. J Chronic Dis. 1987;40(5):373–383; Revisiones sistemáticas de ajuste de riesgo."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Escala Clínica de Fragilidad (CFS 1–9) y Barthel / Lawton-Brody",
            studyTypeBadge = "Metaanálisis IPD (UCI/Agudos) y Revisiones Sistemáticas",
            outcome = "Mortalidad hospitalaria/UCI, 30 días e institucionalización",
            metricsSummary = "CFS ≥ 5 predice de forma independiente mortalidad en UCI/agudos incluso ajustado por SOFA/APACHE (Bruno, Jung, Flaatten et al.). Barthel severo eleva mortalidad hospitalaria (OR ajustados 3,4 a >12). El deterioro en AIVD (Lawton) antecede a la pérdida en ABVD y predice institucionalización.",
            citation = "Bruno RR, Jung C, Flaatten H, et al. (IPD Meta-analysis, VIP/ICU); Rockwood K, et al. CMAJ 2005; Mahoney FI / Lawton MP."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Pfeiffer (SPMSQ), Mini-Mental (MMSE/MEC) y Yesavage (GDS-15)",
            studyTypeBadge = "Metaanálisis Prospectivos y Cohortes Longitudinales (p. ej. ELSA)",
            outcome = "Mortalidad global, delirium y pérdida funcional",
            metricsSummary = "Menor MMSE/mayor error en SPMSQ muestra relación graduada con mortalidad y delirium. En GDS-15: relación dosis-respuesta para mortalidad (HR 1,59 baja, HR 1,80 moderada y HR 2,27 severidad alta); metaanálisis en hipertensión HR 1,32 (IC 95%: 1,23–1,41); en oncología HR 1,12 por cada punto adicional.",
            citation = "Pfeiffer E 1975; Folstein MF / Lobo A; Yesavage JA 1983; ELSA & metaanálisis de depresión en adulto mayor."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Escala de Gijón, Zarit Reducida y Escala de Braden",
            studyTypeBadge = "Metaanálisis Diagnósticos/Pronósticos (Wei, Huang, Pinquart-Sörensen)",
            outcome = "Reingresos 30–90d, institucionalización y úlceras por presión (UPP)",
            metricsSummary = "Braden en UCI (Wei et al. 2020): Se 0,89, Sp 0,28, AUC 0,78; en cirugía (Wei 2012): Se 0,42, Sp 0,84, AUC 0,69; hospital adultos (Huang et al. 2021): AUC ~0,70–0,80. Zarit (Pinquart & Sörensen 2003/2006): predice sobrecarga/depresión del cuidador y se asocia a institucionalización (modulada por demencia y dependencia). Gijón (≥ 10 pts) eleva reingresos precoces a 30–90 días.",
            citation = "Wei M, et al. (2020); Huang C, et al. (2021); Pinquart M & Sörensen S (2003, 2006); García González JV (1999)."
        )
    )

    val references = listOf(
        ClinicalReference(
            title = "VGI / CGA (Revisión Sistemática Cochrane de 29 ECA, N=13.766)",
            citation = "Ellis G, Gardner M, Tsiachristas A, et al. Comprehensive geriatric assessment for older adults admitted to hospital. Cochrane Database Syst Rev. 2017;(9):CD006211. doi:10.1002/14651858.CD006211.pub3."
        ),
        ClinicalReference(
            title = "Índice PROFUND (Cohorte multicéntrica en 33 hospitales, N=1.632)",
            citation = "Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. Development of a new predictive model for polypathological patients. The PROFUND index. Eur J Intern Med. 2011;22(3):311–317. doi:10.1016/j.ejim.2010.11.012."
        ),
        ClinicalReference(
            title = "Índice PALIAR (Mortalidad a 6 meses en crónicos no oncológicos)",
            citation = "Bernabeu-Wittel M, Murcia-Zaragoza J, Hernández-Quiles C, et al. Development of a Six-Month Prognostic Index in Patients With Advanced Chronic Medical Conditions: The PALIAR Score. J Pain Symptom Manage. 2014;47(3):551–565. doi:10.1016/j.jpainsymman.2013.04.011."
        ),
        ClinicalReference(
            title = "Índice PROFUNCTION y Criterios A–H de Ollero",
            citation = "Bernabeu-Wittel M, Ollero-Baturone M, et al. (PROFUNCTION / Simplified PROFUNCTION); Ollero-Baturone M, et al. Proceso Asistencial Integrado: Atención a Pacientes Pluripatológicos (SEMI / Junta de Andalucía)."
        ),
        ClinicalReference(
            title = "Modelo conjunto PROFUND + Nutrición y Registros UMIPIC / RICA / PROFUND-IC",
            citation = "Moretti D, et al. Valoración Global Subjetiva y PROFUND (Medicina B Aires: AUC conjunto 0,788); Registros RICA y PROFUND-IC (SEMI) sobre reducción de reingresos y mortalidad con unidades UMIPIC."
        ),
        ClinicalReference(
            title = "Comorbilidad de Charlson y Fragilidad Clínica (CFS)",
            citation = "Charlson ME, et al. J Chronic Dis. 1987;40(5):373–383; Rockwood K, et al. CMAJ. 2005;173(5):489–495; Bruno RR, Jung C, Flaatten H, et al. (Metaanálisis IPD de CFS en UCI)."
        ),
        ClinicalReference(
            title = "Funcionalidad y Cognición (Barthel, Lawton-Brody, Pfeiffer, MMSE/Lobo, Yesavage)",
            citation = "Mahoney FI, Barthel DW (Md State Med J 1965); Lawton MP, Brody EM (Gerontologist 1969); Pfeiffer E (J Am Geriatr Soc 1975); Folstein MF / Lobo A; Yesavage JA (J Psychiatr Res 1983) y metaanálisis dosis-respuesta GDS."
        ),
        ClinicalReference(
            title = "Social, Cuidadores y Cuidados (Gijón, Zarit, MNA-SF, Braden)",
            citation = "García González JV et al. (Gijón, Aten Primaria 1999); Pinquart M & Sörensen S (metaanálisis de sobrecarga del cuidador 2003/2006); Rubenstein LZ et al. (MNA-SF); Wei M et al. (2020) y Huang C et al. (2021) (metaanálisis escala Braden)."
        )
    )
}

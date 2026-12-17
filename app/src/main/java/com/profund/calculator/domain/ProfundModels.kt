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

object ProfundEvidence {
    val references = listOf(
        ClinicalReference(
            title = "Índice PROFUND (Bernabeu-Wittel et al., 2011)",
            citation = "Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. Development of a new predictive model for polypathological patients. The PROFUND index. Eur J Intern Med. 2011;22(3):311–317."
        ),
        ClinicalReference(
            title = "Índice PALIAR (mortalidad a 6 meses en crónicos no oncológicos)",
            citation = "Bernabeu-Wittel M, Ruiz-Cantero A, Murcia-Zaragoza J, et al. Precisión de los índices PROFUND y PALIAR en enfermedades crónicas médicas no oncológicas avanzadas. J Pain Symptom Manage. 2014;47(3):551–565."
        ),
        ClinicalReference(
            title = "Índice PROFUNCTION (deterioro funcional a 12 meses)",
            citation = "Bernabeu-Wittel M, et al. Desarrollo y validación de un índice pronóstico de deterioro funcional en pacientes pluripatológicos (PROFUNCTION). Consejería de Salud / PAIDI."
        ),
        ClinicalReference(
            title = "Criterios de Pluripatología A–H",
            citation = "Ollero-Baturone M, et al. Proceso Asistencial Integrado: Atención a Pacientes Pluripatológicos. Consejería de Salud, Junta de Andalucía."
        ),
        ClinicalReference(
            title = "Comorbilidad de Charlson",
            citation = "Charlson ME, Pompei P, Ales KL, MacKenzie CR. A new method of classifying prognostic comorbidity in longitudinal studies. J Chronic Dis. 1987;40(5):373–383."
        ),
        ClinicalReference(
            title = "Valoración Funcional y Fragilidad (Barthel, Lawton y Brody, CFS)",
            citation = "Mahoney FI, Barthel DW (Md State Med J, 1965); Lawton MP, Brody EM (Gerontologist, 1969); Rockwood K, et al. Clinical Frailty Scale (CMAJ, 2005)."
        ),
        ClinicalReference(
            title = "Valoración Cognitiva y Psicoafectiva (Pfeiffer, MMSE/Lobo, Yesavage)",
            citation = "Pfeiffer E (J Am Geriatr Soc, 1975); Folstein MF et al. / Lobo A et al. (MEC); Yesavage JA et al. GDS-15 (J Psychiatr Res, 1983)."
        ),
        ClinicalReference(
            title = "Valoración Social, Nutricional y Cuidados (Gijón, Zarit, MNA-SF/VGS, Braden)",
            citation = "García González JV et al. (Escala de Gijón, Aten Primaria 1999); Zarit SH / Gort AM (Zarit reducida 7 ítems); Rubenstein LZ et al. (MNA-SF); Bergstrom N et al. (Braden, Nurs Res 1987)."
        ),
        ClinicalReference(
            title = "Calibración según ámbito y combinación nutricional",
            citation = "En Atención Primaria o programas de gestión intensiva de casos, el PROFUND puede sobreestimar la mortalidad observada. La combinación con valoración nutricional (VGS/MNA) mejora la capacidad discriminativa."
        )
    )
}

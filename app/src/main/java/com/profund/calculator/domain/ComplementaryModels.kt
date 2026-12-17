package com.profund.calculator.domain

enum class ScaleDimension(val label: String, val shortLabel: String) {
    PROGNOSIS_COMORBIDITY("1. Pronóstico y Comorbilidad", "Pronóstico"),
    FUNCTION_FRAILTY("2. Funcionalidad y Fragilidad", "Funcional"),
    COGNITIVE_AFFECTIVE("3. Cognitiva y Psicoafectiva", "Cognitiva"),
    SOCIAL_NUTRITION_CARE("4. Social, Nutrición y Cuidados", "Social/Cuidados")
}

enum class ScaleId(
    val title: String,
    val subtitle: String,
    val dimension: ScaleDimension,
    val alertRuleLabel: String,
    val recommendedSettings: Set<CareSetting>
) {
    PALIAR(
        title = "Índice PALIAR",
        subtitle = "Mortalidad a 6 meses en enfermedad crónica no oncológica avanzada",
        dimension = ScaleDimension.PROGNOSIS_COMORBIDITY,
        alertRuleLabel = "≥ 7,5 pts (riesgo alto 6m)",
        recommendedSettings = setOf(CareSetting.INPATIENT, CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    CHARLSON(
        title = "Índice de Charlson (ajustado por edad)",
        subtitle = "Carga de comorbilidad y supervivencia estimada a 10 años",
        dimension = ScaleDimension.PROGNOSIS_COMORBIDITY,
        alertRuleLabel = "≥ 5 pts (comorbilidad alta)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.PRIMARY_CARE)
    ),
    BARTHEL(
        title = "Índice de Barthel (ABVD)",
        subtitle = "Autonomía en actividades básicas (integrado al PROFUND)",
        dimension = ScaleDimension.FUNCTION_FRAILTY,
        alertRuleLabel = "< 60 pts (dependencia significativa)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.INPATIENT, CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    LAWTON_BRODY(
        title = "Escala de Lawton y Brody (AIVD)",
        subtitle = "Actividades instrumentales: medicación, finanzas y transporte",
        dimension = ScaleDimension.FUNCTION_FRAILTY,
        alertRuleLabel = "< 5 (H) / < 8 (M)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    PROFUNCTION(
        title = "Índice PROFUNCTION",
        subtitle = "Riesgo de deterioro funcional (caída ≥ 20 pts Barthel) a 12 meses",
        dimension = ScaleDimension.FUNCTION_FRAILTY,
        alertRuleLabel = "≥ 4 pts (riesgo alto)",
        recommendedSettings = setOf(CareSetting.INPATIENT, CareSetting.HOSPITAL_DISCHARGE)
    ),
    CLINICAL_FRAILTY(
        title = "Escala Clínica de Fragilidad (CFS)",
        subtitle = "Reserva fisiológica y grado de fragilidad (Rockwood 1–9)",
        dimension = ScaleDimension.FUNCTION_FRAILTY,
        alertRuleLabel = "≥ 5 (fragilidad leve–severa)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.PRIMARY_CARE)
    ),
    PFEIFFER(
        title = "Cuestionario de Pfeiffer (SPMSQ)",
        subtitle = "Cribado de deterioro cognitivo ajustado por nivel educativo",
        dimension = ScaleDimension.COGNITIVE_AFFECTIVE,
        alertRuleLabel = "≥ 3 errores (ajustable por estudio)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    MMSE(
        title = "Mini-Mental (MMSE / MEC Lobo)",
        subtitle = "Cuantificación cognitiva por dominios (30 ó 35 puntos)",
        dimension = ScaleDimension.COGNITIVE_AFFECTIVE,
        alertRuleLabel = "< 24 pts (deterioro cognitivo)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    YESAVAGE(
        title = "Depresión Geriátrica de Yesavage (GDS-15)",
        subtitle = "Cribado de síntomas depresivos en adulto mayor crónico",
        dimension = ScaleDimension.COGNITIVE_AFFECTIVE,
        alertRuleLabel = "≥ 5 pts (sospecha depresión)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    GIJON(
        title = "Valoración Sociofamiliar de Gijón",
        subtitle = "Detección de vulnerabilidad o problema sociofamiliar",
        dimension = ScaleDimension.SOCIAL_NUTRITION_CARE,
        alertRuleLabel = "≥ 10 pts (riesgo social)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    ZARIT(
        title = "Sobrecarga del Cuidador de Zarit (7 ítems)",
        subtitle = "Cribado de sobrecarga intensa / claudicación familiar",
        dimension = ScaleDimension.SOCIAL_NUTRITION_CARE,
        alertRuleLabel = "≥ 17 pts (claudicación)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_DISCHARGE, CareSetting.PRIMARY_CARE)
    ),
    MNA_SF(
        title = "Cribado Nutricional (MNA-SF)",
        subtitle = "Riesgo nutricional (complementa al PROFUND junto con VGS)",
        dimension = ScaleDimension.SOCIAL_NUTRITION_CARE,
        alertRuleLabel = "≤ 11 pts (riesgo o malnutrición)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.INPATIENT, CareSetting.PRIMARY_CARE)
    ),
    BRADEN(
        title = "Escala de Braden (Riesgo UPP)",
        subtitle = "Riesgo de úlceras por presión en movilidad reducida",
        dimension = ScaleDimension.SOCIAL_NUTRITION_CARE,
        alertRuleLabel = "≤ 16 pts (riesgo UPP)",
        recommendedSettings = setOf(CareSetting.HOSPITAL_ADMISSION, CareSetting.INPATIENT)
    )
}

data class ScaleStatusSummary(
    val scaleId: ScaleId,
    val scoreText: String,
    val interpretation: String,
    val isAlert: Boolean
)

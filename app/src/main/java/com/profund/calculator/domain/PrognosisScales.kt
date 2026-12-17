package com.profund.calculator.domain

import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.roundToInt

// ---------------- PALIAR (6-month mortality in non-oncologic advanced chronic disease) ----------------

enum class PaliarCriterion(
    val title: String,
    val points: Double,
    val description: String
) {
    AGE_85_OR_OLDER("Edad ≥ 85 años", 3.0, "Edad igual o superior a 85 años."),
    SEVERE_DYSPNEA("Disnea NYHA IV o mMRC 4", 3.5, "Disnea en reposo o con mínimos esfuerzos al vestirse / no puede salir."),
    ANOREXIA("Anorexia", 3.5, "Pérdida marcada del apetito referida o documentada."),
    PRESSURE_ULCERS("Úlceras por presión (UPP)", 3.0, "Presencia actual de una o más úlceras por presión."),
    ECOG_3_OR_MORE("ECOG ≥ 3", 4.0, "Capacidad de autocuidado muy limitada; en cama o sillón > 50% del día."),
    ALBUMIN_2_5_OR_LESS("Albúmina sérica ≤ 2,5 g/dL", 4.0, "Hipoalbuminemia severa documentada en analítica reciente.")
}

enum class PaliarRiskLevel(
    val label: String,
    val sixMonthMortality: String,
    val isAlert: Boolean
) {
    LOW("Riesgo bajo (0 pts)", "~20,0% – 21,5% a 6 meses", false),
    LOW_INTERMEDIATE("Riesgo bajo–intermedio (3–3,5 pts)", "~30,5% – 33,0% a 6 meses", false),
    INTERMEDIATE_HIGH("Riesgo intermedio–alto (4–7 pts)", "~43,0% – 46,3% a 6 meses", false),
    HIGH("Riesgo alto (≥ 7,5 pts)", "~61,0% – 67,0% a 6 meses", true)
}

data class PaliarResult(
    val score: Double,
    val riskLevel: PaliarRiskLevel,
    val selectedCriteria: Set<PaliarCriterion>
) {
    val formattedScore: String
        get() = if (score % 1.0 == 0.0) "${score.toInt()}" else score.toString().replace('.', ',')
}

object PaliarCalculator {
    const val MAX_SCORE = 21.0

    fun calculate(selected: Set<PaliarCriterion>): PaliarResult {
        val score = selected.sumOf { it.points }
        val risk = when {
            score < 3.0 -> PaliarRiskLevel.LOW
            score <= 3.5 -> PaliarRiskLevel.LOW_INTERMEDIATE
            score <= 7.0 -> PaliarRiskLevel.INTERMEDIATE_HIGH
            else -> PaliarRiskLevel.HIGH
        }
        return PaliarResult(score = score, riskLevel = risk, selectedCriteria = selected)
    }
}

// ---------------- Charlson Comorbidity Index (Age-Adjusted) ----------------

enum class CharlsonAgeBracket(val label: String, val points: Int) {
    UNDER_50("< 50 años", 0),
    AGE_50_59("50 – 59 años", 1),
    AGE_60_69("60 – 69 años", 2),
    AGE_70_79("70 – 79 años", 3),
    AGE_80_OR_MORE("≥ 80 años", 4)
}

enum class CharlsonCondition(val title: String, val points: Int) {
    MYOCARDIAL_INFARCTION("Infarto agudo de miocardio", 1),
    HEART_FAILURE("Insuficiencia cardíaca congestiva", 1),
    PERIPHERAL_VASCULAR("Enfermedad vascular periférica (incluye aneurisma ≥ 6 cm)", 1),
    CEREBROVASCULAR("Enfermedad cerebrovascular (ACV / AIT)", 1),
    DEMENTIA("Demencia", 1),
    CHRONIC_PULMONARY("Enfermedad pulmonar crónica (EPOC, asma, etc.)", 1),
    CONNECTIVE_TISSUE("Enfermedad del tejido conectivo", 1),
    PEPTIC_ULCER("Enfermedad ulcerosa péptica", 1),
    MILD_LIVER("Hepatopatía leve (sin hipertensión portal)", 1),
    DIABETES_UNCOMPLICATED("Diabetes mellitus sin lesión de órgano diana", 1),
    HEMIPLEGIA("Hemiplejia o paraplejia", 2),
    MODERATE_SEVERE_CKD("Enfermedad renal crónica moderada–severa (Cr > 3 mg/dL o diálisis)", 2),
    DIABETES_END_ORGAN("Diabetes mellitus con lesión de órgano diana", 2),
    LOCALIZED_TUMOR("Tumor sólido localizado (sin metástasis)", 2),
    LEUKEMIA("Leucemia", 2),
    LYMPHOMA("Linfoma / mieloma", 2),
    MODERATE_SEVERE_LIVER("Hepatopatía moderada–severa (cirrosis con HTP)", 3),
    METASTATIC_TUMOR("Tumor sólido metastásico", 6),
    AIDS("SIDA (enfermedad definitoria)", 6)
}

data class CharlsonResult(
    val comorbidityScore: Int,
    val agePoints: Int,
    val totalScore: Int,
    val estimatedTenYearSurvivalPercent: Int,
    val isAlert: Boolean
)

object CharlsonCalculator {
    fun calculate(
        selectedConditions: Set<CharlsonCondition>,
        ageBracket: CharlsonAgeBracket
    ): CharlsonResult {
        val comorbidityScore = selectedConditions.sumOf { it.points }
        val total = comorbidityScore + ageBracket.points
        // Formula original Charlson: 0.983^(e^(score * 0.9))
        val rawSurvival = 0.983.pow(exp(total * 0.9)) * 100.0
        val survivalPct = rawSurvival.roundToInt().coerceIn(0, 100)
        return CharlsonResult(
            comorbidityScore = comorbidityScore,
            agePoints = ageBracket.points,
            totalScore = total,
            estimatedTenYearSurvivalPercent = survivalPct,
            isAlert = total >= 5
        )
    }
}

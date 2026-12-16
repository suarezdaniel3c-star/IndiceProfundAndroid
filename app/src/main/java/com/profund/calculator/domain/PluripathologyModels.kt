package com.profund.calculator.domain

enum class PluripathologyCategory(
    val code: String,
    val title: String,
    val criteria: List<String>
) {
    CATEGORY_A(
        code = "A",
        title = "Cardiovascular",
        criteria = listOf(
            "A1. Insuficiencia cardíaca que en estabilidad clínica haya estado en grado II de la NYHA (síntomas con actividad habitual).",
            "A2. Cardiopatía isquémica."
        )
    ),
    CATEGORY_B(
        code = "B",
        title = "Autoinmune sistémica y renal crónica",
        criteria = listOf(
            "B1. Vasculitis y enfermedades autoinmunes sistémicas.",
            "B2. Enfermedad renal crónica: creatinina > 1,4 mg/dL en varones o > 1,3 mg/dL en mujeres (o FGe < 60 mL/min), o proteinuria mantenida durante 3 meses o más."
        )
    ),
    CATEGORY_C(
        code = "C",
        title = "Respiratoria crónica",
        criteria = listOf(
            "C1. Enfermedad respiratoria crónica que en estabilidad clínica haya presentado disnea grado 2 o superior (mMRC), FEV1 < 65% o saturación de O2 <= 90%."
        )
    ),
    CATEGORY_D(
        code = "D",
        title = "Digestiva y hepática crónica",
        criteria = listOf(
            "D1. Enfermedad inflamatoria crónica intestinal.",
            "D2. Hepatopatía crónica con datos de insuficiencia hepatocelular (INR > 1,7, albúmina < 3,5 g/dL o bilirrubina > 2 mg/dL) o hipertensión portal."
        )
    ),
    CATEGORY_E(
        code = "E",
        title = "Neurológica",
        criteria = listOf(
            "E1. Ataque cerebrovascular (ACV / ictus).",
            "E2. Enfermedad neurológica con déficit motor permanente que limite las ABVD (Índice de Barthel < 60).",
            "E3. Enfermedad neurológica con deterioro cognitivo persistente al menos moderado (Pfeiffer con 5 o más errores)."
        )
    ),
    CATEGORY_F(
        code = "F",
        title = "Vascular periférica y diabetes con lesión de órgano diana",
        criteria = listOf(
            "F1. Arteriopatía periférica sintomática.",
            "F2. Diabetes mellitus con retinopatía proliferativa o neuropatía sintomática."
        )
    ),
    CATEGORY_G(
        code = "G",
        title = "Hematológica crónica y oncológica activa",
        criteria = listOf(
            "G1. Anemia crónica por pérdidas digestivas o hemopatía adquirida no curativa con Hb < 10 g/dL en dos determinaciones separadas por más de 3 meses.",
            "G2. Neoplasia sólida o hematológica activa no subsidiaria de tratamiento con intención curativa."
        )
    ),
    CATEGORY_H(
        code = "H",
        title = "Osteoarticular limitante",
        criteria = listOf(
            "H1. Enfermedad osteoarticular crónica que provoque por sí misma limitación para las ABVD (Índice de Barthel < 60)."
        )
    )
}

data class PluripathologyAssessment(
    val selectedCategories: Set<PluripathologyCategory>
) {
    val categoryCount: Int
        get() = selectedCategories.size

    val meetsCriteria: Boolean
        get() = selectedCategories.size >= PluripathologyEvaluator.MIN_CATEGORIES_REQUIRED

    val formattedCodes: String
        get() = PluripathologyCategory.entries
            .filter { it in selectedCategories }
            .joinToString(", ") { it.code }
}

object PluripathologyEvaluator {
    const val MIN_CATEGORIES_REQUIRED = 2

    fun evaluate(selectedCategories: Set<PluripathologyCategory>): PluripathologyAssessment =
        PluripathologyAssessment(selectedCategories = selectedCategories)
}

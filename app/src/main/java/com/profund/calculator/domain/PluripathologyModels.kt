package com.profund.calculator.domain

enum class PluripathologyCategory(
    val code: String,
    val title: String,
    val criteria: List<String>,
    val cohortPrevalence: String,
    val morbidityProfile: String,
    val mortalityProfile: String,
    val recommendedAction: String,
    val morbidityWeight: Int
) {
    CATEGORY_A(
        code = "A",
        title = "Cardiovascular",
        criteria = listOf(
            "A1. Insuficiencia cardíaca que en estabilidad clínica haya estado en grado II de la NYHA (síntomas con actividad habitual).",
            "A2. Cardiopatía isquémica."
        ),
        cohortPrevalence = "Prevalencia ~77%–79% en cohortes PROFUND",
        morbidityProfile = "Principal motor de reingresos hospitalarios precoces y visitas a urgencias por descompensación de IC.",
        mortalityProfile = "Mayor mortalidad a 1 año con PROFUND > 11 (HR 1,84 en el registro RICA) o disnea NYHA III–IV (+3 pts).",
        recommendedAction = "Seguimiento estructurado multidisciplinar (modelo UMIPIC) tras el alta; en IC redujo reingresos y mortalidad a 1 año.",
        morbidityWeight = 2
    ),
    CATEGORY_B(
        code = "B",
        title = "Autoinmune sistémica y renal crónica",
        criteria = listOf(
            "B1. Vasculitis y enfermedades autoinmunes sistémicas.",
            "B2. Enfermedad renal crónica: creatinina > 1,4 mg/dL en varones o > 1,3 mg/dL en mujeres (o FGe < 60 mL/min), o proteinuria mantenida durante 3 meses o más."
        ),
        cohortPrevalence = "Componente cardiorrenal frecuente en cohortes SEMI",
        morbidityProfile = "Alta toxicidad farmacológica, descompensaciones metabólicas y sinergia con IC (síndrome cardiorrenal).",
        mortalityProfile = "Incrementa la mortalidad en síndrome cardiorrenal y suma +2 pts en Charlson si ERC moderada–severa.",
        recommendedAction = "Conciliación terapéutica renal, ajuste de dosis y vigilancia estrecha en síndrome cardiorrenal (A+B).",
        morbidityWeight = 2
    ),
    CATEGORY_C(
        code = "C",
        title = "Respiratoria crónica",
        criteria = listOf(
            "C1. Enfermedad respiratoria crónica que en estabilidad clínica haya presentado disnea grado 2 o superior (mMRC), FEV1 < 65% o saturación de O2 <= 90%."
        ),
        cohortPrevalence = "Prevalencia ~45%–47% en cohortes PROFUND",
        morbidityProfile = "Segunda causa principal de reingresos urgentes recurrentes por agudización infecciosa o insuficiencia respiratoria.",
        mortalityProfile = "Disnea mMRC 3–4 suma +3 pts en PROFUND y disnea mMRC 4 suma +3,5 pts en PALIAR (mortalidad 6m).",
        recommendedAction = "Plan de acción ante agudizaciones, rehabilitación respiratoria y prevención infecciosa.",
        morbidityWeight = 2
    ),
    CATEGORY_D(
        code = "D",
        title = "Digestiva y hepática crónica",
        criteria = listOf(
            "D1. Enfermedad inflamatoria crónica intestinal.",
            "D2. Hepatopatía crónica con datos de insuficiencia hepatocelular (INR > 1,7, albúmina < 3,5 g/dL o bilirrubina > 2 mg/dL) o hipertensión portal."
        ),
        cohortPrevalence = "Presente en cohorte multicéntrica PROFUND",
        morbidityProfile = "Riesgo de desnutrición, ascitis, hemorragia digestiva (anemia), delirium/encefalopatía e hipoalbuminemia.",
        mortalityProfile = "Hipoalbuminemia ≤ 2,5 g/dL (+4 pts en PALIAR) y cirrosis con HTP (+3 pts en Charlson) elevan mortalidad a 6–12 m.",
        recommendedAction = "Cribado nutricional precoz (MNA-SF/VGS), control de anemia y profilaxis de encefalopatía.",
        morbidityWeight = 1
    ),
    CATEGORY_E(
        code = "E",
        title = "Neurológica",
        criteria = listOf(
            "E1. Ataque cerebrovascular (ACV / ictus).",
            "E2. Enfermedad neurológica con déficit motor permanente que limite las ABVD (Índice de Barthel < 60).",
            "E3. Enfermedad neurológica con deterioro cognitivo persistente al menos moderado (Pfeiffer con 5 o más errores)."
        ),
        cohortPrevalence = "Prevalencia ~36%–40% en cohortes PROFUND",
        morbidityProfile = "Fuerte predictor de deterioro funcional a 12 meses (PROFUNCTION), delirium, neumonía aspirativa, UPP e institucionalización.",
        mortalityProfile = "Demencia (OR ~1,89; +3 pts) y delirium (+3 pts) o Barthel < 60 (+4 pts) elevan notablemente la mortalidad a 1 año.",
        recommendedAction = "Valoración geriátrica integral, evaluación de sobrecarga del cuidador (Zarit) y prevención de UPP (Braden).",
        morbidityWeight = 2
    ),
    CATEGORY_F(
        code = "F",
        title = "Vascular periférica y diabetes con lesión de órgano diana",
        criteria = listOf(
            "F1. Arteriopatía periférica sintomática.",
            "F2. Diabetes mellitus con retinopatía proliferativa o neuropatía sintomática."
        ),
        cohortPrevalence = "Carga vascular acumulativa en cohorte PROFUND",
        morbidityProfile = "Riesgo de úlceras vasculares/pie diabético, infecciones de partes blandas, caídas y deterioro funcional progresivo.",
        mortalityProfile = "Aumenta la mortalidad cardiovascular global y suma +2 pts en Charlson ante lesión de órgano diana.",
        recommendedAction = "Cuidado de piel y pies, control metabólico individualizado (evitar hipoglucemias) y revisión de Braden.",
        morbidityWeight = 1
    ),
    CATEGORY_G(
        code = "G",
        title = "Hematológica crónica y oncológica activa",
        criteria = listOf(
            "G1. Anemia crónica por pérdidas digestivas o hemopatía adquirida no curativa con Hb < 10 g/dL en dos determinaciones separadas por más de 3 meses.",
            "G2. Neoplasia sólida o hematológica activa no subsidiaria de tratamiento con intención curativa."
        ),
        cohortPrevalence = "Prevalencia ~25%–26% en cohortes PROFUND",
        morbidityProfile = "Alta carga sintomática, fatiga extrema, anorexia/desnutrición y necesidad frecuente de soporte paliativo.",
        mortalityProfile = "Mayor peso directo sobre mortalidad a 12 meses en PROFUND: neoplasia activa (+6 pts) y Hb < 10 g/dL (+3 pts).",
        recommendedAction = "Planificación anticipada de cuidados, control sintomático, soporte nutricional (MNA-SF) y enfoque paliativo temprano.",
        morbidityWeight = 3
    ),
    CATEGORY_H(
        code = "H",
        title = "Osteoarticular limitante",
        criteria = listOf(
            "H1. Enfermedad osteoarticular crónica que provoque por sí misma limitación para las ABVD (Índice de Barthel < 60)."
        ),
        cohortPrevalence = "Asociada a dependencia basal en cohortes SEMI",
        morbidityProfile = "Inmovilidad, alto riesgo de caídas/fracturas, síndrome de inmovilismo, UPP y dependencia prolongada.",
        mortalityProfile = "Criterio directo de PROFUNCTION (+1 pt) y se asocia a Barthel < 60 (+4 pts en PROFUND).",
        recommendedAction = "Rehabilitación funcional, prevención de caídas y UPP (Braden), y evaluación de barreras en vivienda (Gijón).",
        morbidityWeight = 1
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

    val totalMorbidityWeight: Int
        get() = selectedCategories.sumOf { it.morbidityWeight }

    val detectedSynergies: List<String>
        get() = buildList {
            if (PluripathologyCategory.CATEGORY_A in selectedCategories &&
                PluripathologyCategory.CATEGORY_B in selectedCategories
            ) {
                add("Síndrome cardiorrenal (A + B): mayor riesgo de descompensación aguda y reingreso")
            }
            if (PluripathologyCategory.CATEGORY_A in selectedCategories &&
                PluripathologyCategory.CATEGORY_C in selectedCategories
            ) {
                add("Eje cardiopulmonar (A + C): principal combinación asociada a reingresos urgentes")
            }
            if (PluripathologyCategory.CATEGORY_E in selectedCategories &&
                PluripathologyCategory.CATEGORY_H in selectedCategories
            ) {
                add("Carga neuro-osteoarticular (E + H): alto riesgo de pérdida funcional e inmovilidad")
            }
            if (PluripathologyCategory.CATEGORY_D in selectedCategories &&
                PluripathologyCategory.CATEGORY_G in selectedCategories
            ) {
                add("Eje hemato-digestivo/oncológico (D + G): alto riesgo de desnutrición, anemia e hipoalbuminemia")
            }
            if (categoryCount >= 4) {
                add("≥ 4 categorías clínicas: criterio directo de riesgo de deterioro funcional en PROFUNCTION")
            }
        }
}

object PluripathologyEvaluator {
    const val MIN_CATEGORIES_REQUIRED = 2

    fun evaluate(selectedCategories: Set<PluripathologyCategory>): PluripathologyAssessment =
        PluripathologyAssessment(selectedCategories = selectedCategories)
}

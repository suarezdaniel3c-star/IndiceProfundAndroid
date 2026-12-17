package com.profund.calculator.domain

// ---------------- Cuestionario de Pfeiffer (SPMSQ) ----------------

enum class EducationLevel(val label: String, val errorAdjustment: Int) {
    LOW_OR_NONE("Sin estudios o primaria incompleta (+1 error permitido)", +1),
    STANDARD("Estudios primarios / secundarios completos (baremo estándar)", 0),
    HIGHER("Estudios superiores / universitarios (-1 error permitido)", -1)
}

enum class PfeifferQuestion(val title: String) {
    Q1_DATE("1. ¿Cuál es la fecha de hoy? (día, mes y año)"),
    Q2_DAY("2. ¿Qué día de la semana es hoy?"),
    Q3_PLACE("3. ¿En qué lugar estamos? (nombre del establecimiento/domicilio)"),
    Q4_PHONE_OR_ADDRESS("4. ¿Cuál es su número de teléfono o dirección?"),
    Q5_AGE("5. ¿Cuántos años tiene?"),
    Q6_BIRTHDATE("6. ¿Cuál es su fecha de nacimiento?"),
    Q7_CURRENT_PRESIDENT("7. ¿Quién es el presidente actual del país?"),
    Q8_PREVIOUS_PRESIDENT("8. ¿Quién fue el presidente anterior?"),
    Q9_MOTHER_MAIDEN("9. ¿Cuál es el apellido de soltera de su madre?"),
    Q10_SERIAL_SUBTRACTION("10. Restar de 3 en 3 desde 20 (20, 17, 14, 11, 8, 5, 2)")
}

data class PfeifferResult(
    val rawErrors: Int,
    val adjustedErrors: Int,
    val educationLevel: EducationLevel,
    val interpretation: String,
    val isAlert: Boolean
)

object PfeifferCalculator {
    fun calculate(incorrectQuestions: Set<PfeifferQuestion>, education: EducationLevel): PfeifferResult {
        val raw = incorrectQuestions.size
        // Ajuste: bajo nivel educativo resta 1 error al umbral equivalente (es decir, permite 1 error más);
        // nivel superior suma 1 error al baremo estricto.
        val effectiveErrors = (raw - education.errorAdjustment).coerceIn(0, 10)
        val interpretation = when (effectiveErrors) {
            in 0..2 -> "Función cognitiva normal"
            in 3..4 -> "Sospecha de deterioro cognitivo leve"
            in 5..7 -> "Sospecha de deterioro cognitivo moderado"
            else -> "Sospecha de deterioro cognitivo severo"
        }
        return PfeifferResult(
            rawErrors = raw,
            adjustedErrors = effectiveErrors,
            educationLevel = education,
            interpretation = interpretation,
            isAlert = effectiveErrors >= 3
        )
    }
}

// ---------------- Escala de Depresión Geriátrica de Yesavage (GDS-15) ----------------

enum class YesavageItem(
    val number: Int,
    val question: String,
    val depressiveAnswerIsYes: Boolean
) {
    Q1(1, "1. ¿Está básicamente satisfecho/a con su vida?", false),
    Q2(2, "2. ¿Ha abandonado muchas de sus actividades e intereses?", true),
    Q3(3, "3. ¿Siente que su vida está vacía?", true),
    Q4(4, "4. ¿Se aburre con frecuencia?", true),
    Q5(5, "5. ¿Está de buen ánimo la mayor parte del tiempo?", false),
    Q6(6, "6. ¿Teme que algo malo pueda sucederle?", true),
    Q7(7, "7. ¿Se siente feliz la mayor parte del tiempo?", false),
    Q8(8, "8. ¿Se siente desamparado/a con frecuencia?", true),
    Q9(9, "9. ¿Prefiere quedarse en casa en lugar de salir a hacer cosas nuevas?", true),
    Q10(10, "10. ¿Cree que tiene más problemas de memoria que la mayoría?", true),
    Q11(11, "11. ¿Piensa que es maravilloso estar vivo/a ahora?", false),
    Q12(12, "12. ¿Se siente inútil tal como está actualmente?", true),
    Q13(13, "13. ¿Se siente lleno/a de energía?", false),
    Q14(14, "14. ¿Siente que su situación es desesperanzadora?", true),
    Q15(15, "15. ¿Cree que la mayoría de las personas está mejor que usted?", true)
}

data class YesavageResult(
    val score: Int,
    val interpretation: String,
    val isAlert: Boolean
)

object YesavageCalculator {
    fun defaultNormalSelections(): Map<YesavageItem, Boolean> =
        YesavageItem.entries.associateWith { !it.depressiveAnswerIsYes }

    fun calculate(answersYes: Map<YesavageItem, Boolean>): YesavageResult {
        val score = YesavageItem.entries.count { item ->
            val answeredYes = answersYes[item] ?: !item.depressiveAnswerIsYes
            answeredYes == item.depressiveAnswerIsYes
        }
        val interpretation = when (score) {
            in 0..4 -> "Normal (sin sospecha de depresión)"
            in 5..9 -> "Síntomas depresivos / probable depresión"
            else -> "Depresión establecida (moderada–severa)"
        }
        return YesavageResult(
            score = score,
            interpretation = interpretation,
            isAlert = score >= 5
        )
    }
}

// ---------------- Mini-Mental (MMSE 30 / MEC Lobo 35) ----------------

enum class MmseVariant(
    val label: String,
    val maxScore: Int,
    val attentionMax: Int,
    val languageMax: Int,
    val alertCutoffExclusive: Int
) {
    MMSE_30("MMSE Folstein (0–30 pts; alerta < 24)", 30, 5, 9, 24),
    MEC_LOBO_35("MEC Lobo (0–35 pts; alerta < 24)", 35, 8, 11, 24)
}

enum class MmseDomain(val title: String) {
    ORIENTATION("Orientación temporal y espacial (0–10)"),
    REGISTRATION("Fijación / Registro inmediato (0–3)"),
    ATTENTION("Atención y cálculo"),
    RECALL("Recuerdo diferido (0–3)"),
    LANGUAGE("Lenguaje, repetición y praxias")
}

data class MmseResult(
    val totalScore: Int,
    val variant: MmseVariant,
    val interpretation: String,
    val isAlert: Boolean
)

object MmseCalculator {
    fun maxPointsFor(domain: MmseDomain, variant: MmseVariant): Int = when (domain) {
        MmseDomain.ORIENTATION -> 10
        MmseDomain.REGISTRATION -> 3
        MmseDomain.ATTENTION -> variant.attentionMax
        MmseDomain.RECALL -> 3
        MmseDomain.LANGUAGE -> variant.languageMax
    }

    fun defaultFullScores(variant: MmseVariant): Map<MmseDomain, Int> =
        MmseDomain.entries.associateWith { maxPointsFor(it, variant) }

    fun calculate(scores: Map<MmseDomain, Int>, variant: MmseVariant): MmseResult {
        val total = MmseDomain.entries.sumOf { domain ->
            val max = maxPointsFor(domain, variant)
            (scores[domain] ?: max).coerceIn(0, max)
        }
        val interpretation = when {
            total >= variant.alertCutoffExclusive -> "Sin deterioro cognitivo significativo"
            total >= 19 -> "Deterioro cognitivo leve"
            total >= 10 -> "Deterioro cognitivo moderado"
            else -> "Deterioro cognitivo grave"
        }
        return MmseResult(
            totalScore = total,
            variant = variant,
            interpretation = interpretation,
            isAlert = total < variant.alertCutoffExclusive
        )
    }
}

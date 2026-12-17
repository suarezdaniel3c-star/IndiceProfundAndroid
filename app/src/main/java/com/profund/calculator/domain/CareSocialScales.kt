package com.profund.calculator.domain

// ---------------- Escala Sociofamiliar de Gijón (5–25 pts) ----------------

enum class GijonArea(val title: String, val options: List<Pair<Int, String>>) {
    FAMILY(
        "1. Situación familiar",
        listOf(
            1 to "1 pt · Vive con familia sin dependencia físico/psíquica",
            2 to "2 pts · Vive con cónyuge de similar edad",
            3 to "3 pts · Vive con familia y/o cónyuge y tiene algún grado de dependencia",
            4 to "4 pts · Vive solo y tiene hijos próximos",
            5 to "5 pts · Vive solo y carece de hijos o viven alejados"
        )
    ),
    ECONOMIC(
        "2. Situación económica",
        listOf(
            1 to "1 pt · Más de 1,5 veces el salario mínimo",
            2 to "2 pts · Entre 1 y 1,5 veces el salario mínimo",
            3 to "3 pts · Entre salario mínimo y pensión mínima contributiva",
            4 to "4 pts · Pensión no contributiva",
            5 to "5 pts · Sin ingresos o inferiores al tramo anterior"
        )
    ),
    HOUSING(
        "3. Vivienda",
        listOf(
            1 to "1 pt · Adecuada a las necesidades",
            2 to "2 pts · Barreras arquitectónicas en vivienda o portal",
            3 to "3 pts · Humedades, mala higiene o equipamiento inadecuado",
            4 to "4 pts · Ausencia de ascensor, teléfono o accesibilidad básica",
            5 to "5 pts · Vivienda inadecuada o ausencia de habitabilidad mínima"
        )
    ),
    SOCIAL_RELATIONS(
        "4. Relaciones sociales",
        listOf(
            1 to "1 pt · Mantiene relaciones sociales fuera del domicilio",
            2 to "2 pts · Solo se relaciona con familia y vecinos, sale de casa",
            3 to "3 pts · Solo se relaciona con familia o solo vecinos, sale de casa",
            4 to "4 pts · No sale del domicilio; recibe visitas al menos 1 vez/semana",
            5 to "5 pts · No sale ni recibe visitas (< 1 vez/semana / aislamiento)"
        )
    ),
    SOCIAL_SUPPORT(
        "5. Apoyos de la red social",
        listOf(
            1 to "1 pt · Con apoyo familiar/vecinal o no necesita apoyo",
            2 to "2 pts · Apoyo social formal suficiente / ayuda domiciliaria",
            3 to "3 pts · Soporte social existente pero insuficiente",
            4 to "4 pts · Cuidador inadecuado o pendiente de ingreso residencial",
            5 to "5 pts · Sin soporte social ni cuidador necesitándolo"
        )
    )
}

data class GijonResult(
    val totalScore: Int,
    val interpretation: String,
    val isAlert: Boolean
)

object GijonCalculator {
    fun defaultSelection(): Map<GijonArea, Int> = GijonArea.entries.associateWith { 1 }

    fun calculate(selections: Map<GijonArea, Int>): GijonResult {
        val total = GijonArea.entries.sumOf { (selections[it] ?: 1).coerceIn(1, 5) }
        val interpretation = when {
            total <= 9 -> "Situación social aceptable"
            total <= 14 -> "Riesgo social (requiere seguimiento / trabajo social)"
            else -> "Problema social establecido (intervención prioritaria)"
        }
        return GijonResult(
            totalScore = total,
            interpretation = interpretation,
            isAlert = total >= 10
        )
    }
}

// ---------------- Escala de Zarit Reducida (7 ítems, 7–35 pts) ----------------

enum class ZaritShortItem(val title: String) {
    Z1("1. ¿Siente que por el tiempo que dedica al paciente no tiene tiempo para usted?"),
    Z2("2. ¿Se siente agobiado/a al intentar compatibilizar cuidados, familia y trabajo?"),
    Z3("3. ¿Siente que el paciente afecta negativamente su relación con otros familiares?"),
    Z4("4. ¿Siente que su salud se ha resentido por cuidar al paciente?"),
    Z5("5. ¿Siente que no tiene tanta intimidad como quisiera por el cuidado?"),
    Z6("6. ¿Siente que ha perdido el control de su vida desde la enfermedad del paciente?"),
    Z7("7. En general, ¿se siente muy sobrecargado/a por el cuidado?")
}

enum class ZaritFrequency(val points: Int, val label: String) {
    NEVER(1, "1 · Nunca"),
    RARELY(2, "2 · Casi nunca"),
    SOMETIMES(3, "3 · A veces"),
    OFTEN(4, "4 · Bastantes veces"),
    ALMOST_ALWAYS(5, "5 · Casi siempre")
}

data class ZaritResult(
    val totalScore: Int,
    val interpretation: String,
    val isAlert: Boolean
)

object ZaritCalculator {
    fun defaultSelection(): Map<ZaritShortItem, Int> = ZaritShortItem.entries.associateWith { 1 }

    fun calculate(selections: Map<ZaritShortItem, Int>): ZaritResult {
        val total = ZaritShortItem.entries.sumOf { (selections[it] ?: 1).coerceIn(1, 5) }
        val interpretation = if (total >= 17) {
            "Sobrecarga intensa / claudicación del cuidador (≥ 17 pts)"
        } else {
            "Sin sobrecarga intensa (< 17 pts)"
        }
        return ZaritResult(totalScore = total, interpretation = interpretation, isAlert = total >= 17)
    }
}

// ---------------- MNA-SF (Mini Nutritional Assessment Short-Form, 0–14 pts) ----------------

enum class MnaSfItem(val title: String, val options: List<Pair<Int, String>>) {
    INTAKE(
        "A. Disminución de la ingesta en los últimos 3 meses",
        listOf(
            2 to "2 pts · Sin disminución de la ingesta",
            1 to "1 pt · Pérdida de apetito moderada",
            0 to "0 pts · Pérdida grave de apetito / ingesta"
        )
    ),
    WEIGHT_LOSS(
        "B. Pérdida de peso en los últimos 3 meses",
        listOf(
            3 to "3 pts · Sin pérdida de peso",
            2 to "2 pts · No lo sabe",
            1 to "1 pt · Pérdida entre 1 y 3 kg",
            0 to "0 pts · Pérdida > 3 kg"
        )
    ),
    MOBILITY(
        "C. Movilidad",
        listOf(
            2 to "2 pts · Sale de su domicilio",
            1 to "1 pt · Autónomo en el interior, no sale de casa",
            0 to "0 pts · De la cama al sillón"
        )
    ),
    ACUTE_STRESS(
        "D. Enfermedad aguda o estrés psicológico en últimos 3 meses",
        listOf(
            2 to "2 pts · No",
            0 to "0 pts · Sí"
        )
    ),
    NEUROPSYCHOLOGICAL(
        "E. Problemas neuropsicológicos",
        listOf(
            2 to "2 pts · Sin problemas psicológicos",
            1 to "1 pt · Demencia o depresión leve",
            0 to "0 pts · Demencia o depresión grave"
        )
    ),
    BMI_OR_CALF(
        "F. IMC (o circunferencia de pantorrilla si no se dispone de peso/talla)",
        listOf(
            3 to "3 pts · IMC ≥ 23 (o pantorrilla ≥ 31 cm)",
            2 to "2 pts · IMC 21 a < 23",
            1 to "1 pt · IMC 19 a < 21",
            0 to "0 pts · IMC < 19 (o pantorrilla < 31 cm)"
        )
    )
}

data class MnaSfResult(
    val totalScore: Int,
    val interpretation: String,
    val isAlert: Boolean
)

object MnaSfCalculator {
    fun defaultNormalSelection(): Map<MnaSfItem, Int> =
        MnaSfItem.entries.associateWith { it.options.first().first }

    fun calculate(selections: Map<MnaSfItem, Int>): MnaSfResult {
        val total = MnaSfItem.entries.sumOf { selections[it] ?: 0 }
        val interpretation = when (total) {
            in 12..14 -> "Estado nutricional normal"
            in 8..11 -> "Riesgo de malnutrición (completar VGS / MNA)"
            else -> "Malnutrición / Desnutrición (intervención nutricional)"
        }
        return MnaSfResult(totalScore = total, interpretation = interpretation, isAlert = total <= 11)
    }
}

// ---------------- Escala de Braden (Riesgo UPP, 6–23 pts) ----------------

enum class BradenItem(val title: String, val options: List<Pair<Int, String>>) {
    SENSORY(
        "1. Percepción sensorial",
        listOf(
            4 to "4 pts · Sin limitaciones",
            3 to "3 pts · Ligeramente limitada",
            2 to "2 pts · Muy limitada",
            1 to "1 pt · Completamente limitada"
        )
    ),
    MOISTURE(
        "2. Exposición a la humedad",
        listOf(
            4 to "4 pts · Raramente húmeda",
            3 to "3 pts · Ocasionalmente húmeda",
            2 to "2 pts · A menudo húmeda",
            1 to "1 pt · Constantemente húmeda"
        )
    ),
    ACTIVITY(
        "3. Actividad física",
        listOf(
            4 to "4 pts · Deambula frecuentemente",
            3 to "3 pts · Deambula ocasionalmente",
            2 to "2 pts · En silla",
            1 to "1 pt · Encamado"
        )
    ),
    MOBILITY(
        "4. Movilidad",
        listOf(
            4 to "4 pts · Sin limitaciones",
            3 to "3 pts · Ligeramente limitada",
            2 to "2 pts · Muy limitada",
            1 to "1 pt · Completamente inmóvil"
        )
    ),
    NUTRITION(
        "5. Nutrición",
        listOf(
            4 to "4 pts · Excelente",
            3 to "3 pts · Adecuada",
            2 to "2 pts · Probablemente inadecuada",
            1 to "1 pt · Muy pobre"
        )
    ),
    FRICTION_SHEAR(
        "6. Roce y peligro de lesiones (fricción/cizallamiento)",
        listOf(
            3 to "3 pts · No existe problema aparente",
            2 to "2 pts · Problema potencial",
            1 to "1 pt · Problema"
        )
    )
}

data class BradenResult(
    val totalScore: Int,
    val interpretation: String,
    val isAlert: Boolean
)

object BradenCalculator {
    fun defaultNoRiskSelection(): Map<BradenItem, Int> =
        BradenItem.entries.associateWith { it.options.first().first }

    fun calculate(selections: Map<BradenItem, Int>): BradenResult {
        val total = BradenItem.entries.sumOf { selections[it] ?: 1 }
        val interpretation = when {
            total >= 17 -> "Sin riesgo o riesgo mínimo (> 16 pts)"
            total >= 15 -> "Riesgo bajo de UPP (15–16 pts)"
            total >= 13 -> "Riesgo moderado de UPP (13–14 pts)"
            else -> "Riesgo alto de UPP (< 13 pts)"
        }
        return BradenResult(totalScore = total, interpretation = interpretation, isAlert = total <= 16)
    }
}

package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ComplementaryScalesTest {

    @Test
    fun `PALIAR calcula pesos decimales y estratos a 6 meses correctamente`() {
        val low = PaliarCalculator.calculate(emptySet())
        assertEquals("0", low.formattedScore)
        assertEquals(PaliarRiskLevel.LOW, low.riskLevel)
        assertFalse(low.riskLevel.isAlert)

        val lowInt = PaliarCalculator.calculate(setOf(PaliarCriterion.ANOREXIA))
        assertEquals("3,5", lowInt.formattedScore)
        assertEquals(PaliarRiskLevel.LOW_INTERMEDIATE, lowInt.riskLevel)

        val midHigh = PaliarCalculator.calculate(setOf(PaliarCriterion.ECOG_3_OR_MORE, PaliarCriterion.AGE_85_OR_OLDER))
        assertEquals("7", midHigh.formattedScore)
        assertEquals(PaliarRiskLevel.INTERMEDIATE_HIGH, midHigh.riskLevel)

        val high = PaliarCalculator.calculate(setOf(PaliarCriterion.ECOG_3_OR_MORE, PaliarCriterion.ANOREXIA))
        assertEquals("7,5", high.formattedScore)
        assertEquals(PaliarRiskLevel.HIGH, high.riskLevel)
        assertTrue(high.riskLevel.isAlert)
    }

    @Test
    fun `Charlson suma pesos de comorbilidad y edad correctamente`() {
        val result = CharlsonCalculator.calculate(
            selectedConditions = setOf(
                CharlsonCondition.HEART_FAILURE,       // +1
                CharlsonCondition.MODERATE_SEVERE_CKD, // +2
                CharlsonCondition.METASTATIC_TUMOR     // +6
            ),
            ageBracket = CharlsonAgeBracket.AGE_80_OR_MORE // +4
        )
        assertEquals(9, result.comorbidityScore)
        assertEquals(4, result.agePoints)
        assertEquals(13, result.totalScore)
        assertTrue(result.isAlert)
    }

    @Test
    fun `Lawton y Brody aplica puntos de corte segun sexo de referencia`() {
        val base = LawtonBrodyCalculator.defaultIndependentSelection()
        val sixPoints = base + (LawtonActivity.HOUSEKEEPING to 0) + (LawtonActivity.LAUNDRY to 0)

        val female = LawtonBrodyCalculator.calculate(sixPoints, ReferenceSex.FEMALE)
        val male = LawtonBrodyCalculator.calculate(sixPoints, ReferenceSex.MALE)

        assertEquals(6, female.totalScore)
        assertTrue(female.isAlert)   // < 8 en mujer
        assertFalse(male.isAlert)    // >= 5 en varón
    }

    @Test
    fun `PROFUNCTION estratifica bajo intermedio y alto`() {
        assertEquals(ProfunctionRiskLevel.LOW, ProfunctionCalculator.calculate(emptySet()).riskLevel)
        assertEquals(
            ProfunctionRiskLevel.INTERMEDIATE,
            ProfunctionCalculator.calculate(setOf(ProfunctionCriterion.AGE_85_OR_OLDER)).riskLevel
        )
        val high = ProfunctionCalculator.calculate(
            setOf(
                ProfunctionCriterion.AGE_85_OR_OLDER,
                ProfunctionCriterion.SEVERE_DYSPNEA,
                ProfunctionCriterion.BARTHEL_UNDER_60,
                ProfunctionCriterion.SOCIAL_RISK
            )
        )
        assertEquals(ProfunctionRiskLevel.HIGH, high.riskLevel)
        assertTrue(high.riskLevel.isAlert)
    }

    @Test
    fun `CFS alerta desde nivel 5`() {
        assertFalse(ClinicalFrailtyCalculator.evaluate(ClinicalFrailtyLevel.VULNERABLE).isAlert)
        assertTrue(ClinicalFrailtyCalculator.evaluate(ClinicalFrailtyLevel.MILDLY_FRAIL).isAlert)
    }

    @Test
    fun `Pfeiffer ajusta errores segun nivel educativo`() {
        val threeErrors = setOf(
            PfeifferQuestion.Q1_DATE,
            PfeifferQuestion.Q8_PREVIOUS_PRESIDENT,
            PfeifferQuestion.Q10_SERIAL_SUBTRACTION
        )
        val lowEdu = PfeifferCalculator.calculate(threeErrors, EducationLevel.LOW_OR_NONE)
        val stdEdu = PfeifferCalculator.calculate(threeErrors, EducationLevel.STANDARD)
        val highEdu = PfeifferCalculator.calculate(setOf(PfeifferQuestion.Q1_DATE, PfeifferQuestion.Q8_PREVIOUS_PRESIDENT), EducationLevel.HIGHER)

        assertFalse(lowEdu.isAlert)  // 3 - 1 = 2 errores ajustados
        assertTrue(stdEdu.isAlert)   // 3 errores
        assertTrue(highEdu.isAlert)  // 2 - (-1) = 3 errores ajustados
    }

    @Test
    fun `Yesavage GDS-15 invierte items positivos y alerta en 5 o mas`() {
        val answers = YesavageCalculator.defaultNormalSelections().toMutableMap()
        // Items invertidos (respuesta "No" suma 1): Q1, Q5, Q7, Q11, Q13
        answers[YesavageItem.Q1] = false
        answers[YesavageItem.Q5] = false
        answers[YesavageItem.Q7] = false
        answers[YesavageItem.Q11] = false
        // Item directo (respuesta "Sí" suma 1): Q2
        answers[YesavageItem.Q2] = true

        val result = YesavageCalculator.calculate(answers)
        assertEquals(5, result.score)
        assertTrue(result.isAlert)
    }

    @Test
    fun `MMSE y MEC Lobo evaluan punto de corte menor a 24`() {
        val mmseNormal = MmseCalculator.calculate(MmseCalculator.defaultFullScores(MmseVariant.MMSE_30), MmseVariant.MMSE_30)
        assertEquals(30, mmseNormal.totalScore)
        assertFalse(mmseNormal.isAlert)

        val lowScores = MmseCalculator.defaultFullScores(MmseVariant.MMSE_30) + (MmseDomain.ORIENTATION to 3)
        val mmseAlert = MmseCalculator.calculate(lowScores, MmseVariant.MMSE_30)
        assertEquals(23, mmseAlert.totalScore)
        assertTrue(mmseAlert.isAlert)
    }

    @Test
    fun `Gijon Zarit MNA-SF y Braden respetan sus puntos de corte`() {
        val gijonAlert = GijonCalculator.calculate(
            GijonCalculator.defaultSelection() + (GijonArea.FAMILY to 4) + (GijonArea.HOUSING to 3) + (GijonArea.SOCIAL_SUPPORT to 3)
        )
        assertEquals(12, gijonAlert.totalScore)
        assertTrue(gijonAlert.isAlert) // >= 10

        val zaritAlert = ZaritCalculator.calculate(
            ZaritCalculator.defaultSelection() + (ZaritShortItem.Z1 to 5) + (ZaritShortItem.Z2 to 5) + (ZaritShortItem.Z3 to 3)
        )
        assertEquals(17, zaritAlert.totalScore)
        assertTrue(zaritAlert.isAlert) // >= 17

        val mnaAlert = MnaSfCalculator.calculate(
            MnaSfCalculator.defaultNormalSelection() + (MnaSfItem.WEIGHT_LOSS to 0)
        )
        assertEquals(11, mnaAlert.totalScore)
        assertTrue(mnaAlert.isAlert) // <= 11

        val bradenAlert = BradenCalculator.calculate(
            BradenCalculator.defaultNoRiskSelection() + (BradenItem.SENSORY to 1) + (BradenItem.MOBILITY to 1) + (BradenItem.ACTIVITY to 3)
        )
        assertEquals(16, bradenAlert.totalScore)
        assertTrue(bradenAlert.isAlert) // <= 16
    }
}

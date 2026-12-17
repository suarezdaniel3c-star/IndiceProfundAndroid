package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class JointMorbimortalityCalculatorTest {

    @Test
    fun `paciente sin criterios ni alertas presenta riesgo conjunto bajo`() {
        val profund = ProfundCalculator.calculate(emptySet(), CareSetting.PRIMARY_CARE)
        val joint = JointMorbimortalityCalculator.calculate(
            profundResult = profund,
            paliarResult = null,
            charlsonResult = null,
            appliedBarthelScore = null,
            lawtonResult = null,
            profunctionResult = null,
            cfsResult = null,
            pfeifferResult = null,
            mmseResult = null,
            yesavageResult = null,
            gijonResult = null,
            zaritResult = null,
            mnaSfResult = null,
            bradenResult = null
        )

        assertEquals(JointGlobalRiskLevel.LOW, joint.globalLevel)
        assertEquals(AxisRiskTier.LOW, joint.mortalityTier)
        assertEquals(AxisRiskTier.LOW, joint.readmissionMorbidityTier)
        assertEquals(AxisRiskTier.LOW, joint.functionalDependenceTier)
        assertEquals(1, joint.evaluatedDimensionsCount)
    }

    @Test
    fun `sinergias Ollero A B C E H se detectan con perfil por categoria`() {
        val assessment = PluripathologyEvaluator.evaluate(
            setOf(
                PluripathologyCategory.CATEGORY_A,
                PluripathologyCategory.CATEGORY_B,
                PluripathologyCategory.CATEGORY_C,
                PluripathologyCategory.CATEGORY_E
            )
        )
        assertTrue(assessment.meetsCriteria)
        assertEquals(4, assessment.categoryCount)
        assertTrue(assessment.detectedSynergies.any { it.contains("cardiorrenal (A + B)") })
        assertTrue(assessment.detectedSynergies.any { it.contains("cardiopulmonar (A + C)") })
        assertTrue(assessment.detectedSynergies.any { it.contains("PROFUNCTION") })

        val profund = ProfundCalculator.calculate(
            selectedCriteria = setOf(ProfundCriterion.AGE_85_OR_OLDER),
            setting = CareSetting.HOSPITAL_DISCHARGE,
            pluripathologyAssessment = assessment
        )
        val joint = JointMorbimortalityCalculator.calculate(
            profundResult = profund,
            paliarResult = null,
            charlsonResult = null,
            appliedBarthelScore = null,
            lawtonResult = null,
            profunctionResult = null,
            cfsResult = null,
            pfeifferResult = null,
            mmseResult = null,
            yesavageResult = null,
            gijonResult = null,
            zaritResult = null,
            mnaSfResult = null,
            bradenResult = null
        )

        assertEquals(4, joint.categoryFindings.size)
        assertEquals(AxisRiskTier.HIGH, joint.readmissionMorbidityTier)
        assertTrue(joint.evidenceBasedPlan.any { it.contains("UMIPIC") })
    }

    @Test
    fun `calculo conjunto escala a critico cuando concurren mortalidad alta desnutricion y deterioro funcional`() {
        val assessment = PluripathologyEvaluator.evaluate(
            setOf(PluripathologyCategory.CATEGORY_A, PluripathologyCategory.CATEGORY_G)
        )
        val profund = ProfundCalculator.calculate(
            selectedCriteria = setOf(
                ProfundCriterion.ACTIVE_NEOPLASIA,
                ProfundCriterion.BARTHEL_UNDER_60,
                ProfundCriterion.FOUR_OR_MORE_ADMISSIONS
            ),
            setting = CareSetting.INPATIENT,
            computedBarthelScore = 40,
            pluripathologyAssessment = assessment
        )
        val mnaAlert = MnaSfCalculator.calculate(
            MnaSfCalculator.defaultNormalSelection() + (MnaSfItem.WEIGHT_LOSS to 0)
        )
        val profunctionHigh = ProfunctionCalculator.calculate(
            setOf(
                ProfunctionCriterion.AGE_85_OR_OLDER,
                ProfunctionCriterion.BARTHEL_UNDER_60,
                ProfunctionCriterion.SEVERE_DYSPNEA,
                ProfunctionCriterion.SOCIAL_RISK
            )
        )
        val cfsAlert = ClinicalFrailtyCalculator.evaluate(ClinicalFrailtyLevel.MODERATELY_FRAIL)
        val bradenAlert = BradenCalculator.calculate(
            BradenCalculator.defaultNoRiskSelection() + (BradenItem.SENSORY to 1) + (BradenItem.MOBILITY to 1) + (BradenItem.ACTIVITY to 3)
        )

        val joint = JointMorbimortalityCalculator.calculate(
            profundResult = profund,
            paliarResult = null,
            charlsonResult = null,
            appliedBarthelScore = 40,
            lawtonResult = null,
            profunctionResult = profunctionHigh,
            cfsResult = cfsAlert,
            pfeifferResult = null,
            mmseResult = null,
            yesavageResult = null,
            gijonResult = null,
            zaritResult = null,
            mnaSfResult = mnaAlert,
            bradenResult = bradenAlert
        )

        assertEquals(JointGlobalRiskLevel.CRITICAL, joint.globalLevel)
        assertEquals(AxisRiskTier.HIGH, joint.mortalityTier)
        assertEquals(AxisRiskTier.HIGH, joint.readmissionMorbidityTier)
        assertEquals(AxisRiskTier.HIGH, joint.functionalDependenceTier)
        assertTrue(joint.evidenceBasedPlan.any { it.contains("Cochrane") })
        assertTrue(joint.evidenceBasedPlan.any { it.contains("AUC 0,788") })
    }
}

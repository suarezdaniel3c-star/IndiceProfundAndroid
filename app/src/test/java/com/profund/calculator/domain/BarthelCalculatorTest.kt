package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BarthelCalculatorTest {

    @Test
    fun `seleccion independiente por defecto suma 100 puntos`() {
        val defaults = BarthelCalculator.defaultIndependentSelection()
        val score = BarthelCalculator.calculateScore(defaults)

        assertEquals(100, score)
        assertEquals("Independiente", BarthelCalculator.dependencyCategory(score))
        assertFalse(BarthelCalculator.meetsProfundThreshold(score))
    }

    @Test
    fun `todas las actividades dependientes suman 0 puntos`() {
        val dependent = BarthelActivity.entries.associateWith { 0 }
        val score = BarthelCalculator.calculateScore(dependent)

        assertEquals(0, score)
        assertEquals("Dependencia total", BarthelCalculator.dependencyCategory(score))
        assertTrue(BarthelCalculator.meetsProfundThreshold(score))
    }

    @Test
    fun `umbral PROFUND menor a 60 y categorias de dependencia son exactos`() {
        assertTrue(BarthelCalculator.meetsProfundThreshold(59))
        assertFalse(BarthelCalculator.meetsProfundThreshold(60))

        assertEquals("Dependencia total", BarthelCalculator.dependencyCategory(15))
        assertEquals("Dependencia grave", BarthelCalculator.dependencyCategory(20))
        assertEquals("Dependencia grave", BarthelCalculator.dependencyCategory(35))
        assertEquals("Dependencia moderada", BarthelCalculator.dependencyCategory(40))
        assertEquals("Dependencia moderada", BarthelCalculator.dependencyCategory(55))
        assertEquals("Dependencia leve", BarthelCalculator.dependencyCategory(60))
        assertEquals("Dependencia leve", BarthelCalculator.dependencyCategory(95))
        assertEquals("Independiente", BarthelCalculator.dependencyCategory(100))
    }
}

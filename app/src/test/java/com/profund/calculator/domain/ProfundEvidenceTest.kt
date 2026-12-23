package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfundEvidenceTest {
    private val identifier = Regex("""doi:10\.\d{4,9}/[^\s;,]+|PMID \d{7,8}""")

    private fun ids(text: String) = identifier.findAll(text).map { it.value.trimEnd('.', ')') }.toSet()

    @Test
    fun `cada referencia tiene DOI o PMID salvo el proceso asistencial de la Junta`() {
        val entries = ProfundEvidence.references.flatMap { it.citation.split("\n\n") }
        val withoutId = entries.filter { ids(it).isEmpty() }
        assertEquals(1, withoutId.size)
        assertTrue(withoutId.single().contains("Junta de Andalucía"))
    }

    @Test
    fun `cada estudio citado por outcome figura en la bibliografia`() {
        val bibliography = ProfundEvidence.references.flatMap { ids(it.citation) }.toSet()
        ProfundEvidence.outcomeStudies.forEach { study ->
            val cited = ids(study.citation)
            assertTrue("Sin DOI ni PMID: ${study.scaleOrDomain}", cited.isNotEmpty())
            assertEquals("Falta en la bibliografía: ${study.scaleOrDomain}", emptySet<String>(), cited - bibliography)
        }
    }

    @Test
    fun `los titulos usados como clave en la lista no se repiten`() {
        val studies = ProfundEvidence.outcomeStudies.map { it.scaleOrDomain }
        val references = ProfundEvidence.references.map { it.title }
        assertEquals(studies.size, studies.toSet().size)
        assertEquals(references.size, references.toSet().size)
    }
}

package com.profund.calculator

import android.content.res.Configuration
import android.graphics.Bitmap
import android.os.ParcelFileDescriptor
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.hasAnyDescendant
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.profund.calculator.domain.ProfundEvidence
import java.io.File
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Recorre la app real en un dispositivo, en tema claro y oscuro, y guarda capturas. */
@RunWith(AndroidJUnit4::class)
class AppFlowTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    @After
    fun restoreLightTheme() {
        shell("cmd uimode night no")
    }

    @Test
    fun fullAssessment_lightTheme() = runAssessment(dark = false)

    @Test
    fun fullAssessment_darkTheme() = runAssessment(dark = true)

    private fun runAssessment(dark: Boolean) {
        val theme = if (dark) "oscuro" else "claro"
        shell("cmd uimode night ${if (dark) "yes" else "no"}")

        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val night = activity.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
                assertEquals(dark, night == Configuration.UI_MODE_NIGHT_YES)
            }

            assertAppHasFocus()
            assertScore(0)
            screenshot("$theme-1-profund-inicial")
            assertPageBackground(if (dark) 0xFF0F1419.toInt() else 0xFFF8FAFC.toInt())

            // Viñeta 3 de docs/MARS_ACCESSIBILITY_MATRIX.md: 6 + 3 + 3 + 3 + 2 = 17 puntos
            VIGNETTE_3.forEach { title ->
                scrollTo(hasText(title))
                compose.onNode(hasText(title) and isToggleable()).assertIsOff().performClick().assertIsOn()
            }
            screenshot("$theme-2-criterios")
            assertScore(17)
            compose.onNode(hasContentDescription("Riesgo alto (11–30 pts)", substring = true)).assertIsDisplayed()
            screenshot("$theme-3-riesgo-alto")

            // PALIAR: 3 + 3,5 + 3,5 = 10 puntos, por encima del corte de alerta
            openTab("Escalas")
            scrollTo(hasText("Evaluar escala"))
            screenshot("$theme-4-escalas")
            compose.onAllNodes(hasText("Evaluar escala")).onFirst().performClick()
            val sheet = compose.onNode(hasScrollToNodeAction() and hasAnyDescendant(isToggleable()))
            PALIAR_ITEMS.forEach { item ->
                sheet.performScrollToNode(hasText(item))
                compose.onNode(hasText(item) and isToggleable()).performClick().assertIsOn()
            }
            compose.onNode(hasText("Puntaje: 10 / 21", substring = true)).assertIsDisplayed()
            screenshot("$theme-5-hoja-paliar")
            compose.onNode(hasText("Guardar evaluación")).performClick()

            openTab("Resumen")
            compose.onNode(hasText("Alertas clínicas activas (2)")).assertIsDisplayed()
            screenshot("$theme-6-resumen")

            openTab("Evidencia")
            compose.onNode(hasText("HIPP — Evidencia y Guía por Escenario")).assertIsDisplayed()
            screenshot("$theme-7-evidencia")
            // Los títulos de la bibliografía son claves de la lista: se recorren todos en pantalla
            ProfundEvidence.references.forEach { reference ->
                scrollTo(hasText(reference.title))
                compose.onNode(hasText(reference.title)).assertIsDisplayed()
            }
            screenshot("$theme-8-bibliografia")

            compose.onNode(hasContentDescription("Reiniciar valoración")).performClick()
            openTab("PROFUND")
            assertScore(0)
        }
    }

    private fun assertScore(points: Int) {
        val score = hasContentDescription("Puntaje PROFUND: $points de 30 puntos", substring = true)
        scrollTo(score)
        compose.onNode(score).assertIsDisplayed()
    }

    /** Falla, diciendo cuál es, si otra ventana (p. ej. un aviso del sistema) tapa la app. */
    private fun assertAppHasFocus() {
        var focus = ""
        repeat(20) {
            focus = shell("dumpsys window").lineSequence().filter { "mCurrentFocus" in it }.joinToString()
            if ("${instrumentation.targetContext.packageName}/" in focus) return
            Thread.sleep(500)
        }
        throw AssertionError("Otra ventana tapa la app: $focus")
    }

    /** El margen izquierdo de la lista deja ver el fondo de página: debe ser el azul de marca. */
    private fun assertPageBackground(expected: Int) {
        val app = compose.onRoot().captureToImage().asAndroidBitmap()
        val inApp = app.getPixel(4, app.height / 2)
        assertEquals("Fondo de la app", Integer.toHexString(expected), Integer.toHexString(inApp))

        val screen = checkNotNull(instrumentation.uiAutomation.takeScreenshot())
            .copy(Bitmap.Config.ARGB_8888, false)
        val onScreen = screen.getPixel(4, screen.height / 2)
        assertEquals("Pantalla tapada o atenuada", Integer.toHexString(expected), Integer.toHexString(onScreen))
    }

    private fun openTab(label: String) {
        compose.onNode(hasText(label) and isSelectable()).performClick()
        compose.waitForIdle()
    }

    private fun scrollTo(matcher: SemanticsMatcher) {
        compose.onNode(hasScrollToNodeAction()).performScrollToNode(matcher)
    }

    private fun screenshot(name: String) {
        compose.waitForIdle()
        instrumentation.waitForIdleSync()
        // AGP copia esta carpeta a build/outputs/connected_android_test_additional_output
        val dir = InstrumentationRegistry.getArguments().getString("additionalTestOutputDir") ?: return
        val bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        File(dir).mkdirs()
        File(dir, "$name.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun shell(command: String): String {
        val output = instrumentation.uiAutomation.executeShellCommand(command)
        return ParcelFileDescriptor.AutoCloseInputStream(output).use { it.readBytes().decodeToString() }
    }

    private companion object {
        val VIGNETTE_3 = listOf(
            "Neoplasia activa",
            "Demencia",
            "Delirium en el último ingreso",
            "Hemoglobina menor a 10 g/dL",
            "Sin cuidador o cuidador distinto al cónyuge"
        )
        val PALIAR_ITEMS = listOf("Edad ≥ 85 años", "Disnea NYHA IV o mMRC 4", "Anorexia")
    }
}

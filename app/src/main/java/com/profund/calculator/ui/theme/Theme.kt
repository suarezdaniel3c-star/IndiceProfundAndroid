package com.profund.calculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.profund.calculator.domain.RiskLevel

private val LightColors = lightColorScheme(
    primary = Color(0xFF005A8D),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD0E7FF),
    onPrimaryContainer = Color(0xFF001D33),
    secondary = Color(0xFF476072),
    onSecondary = Color(0xFFFFFFFF),
    surface = Color(0xFFF8FAFC),
    onSurface = Color(0xFF12181E),
    surfaceVariant = Color(0xFFE4ECF2),
    onSurfaceVariant = Color(0xFF3A4854),
    background = Color(0xFFF8FAFC),
    onBackground = Color(0xFF12181E),
    secondaryContainer = Color(0xFFC9DAE8),
    onSecondaryContainer = Color(0xFF0B1D2A),
    surfaceContainerLow = Color(0xFFF2F6FA),
    surfaceContainer = Color(0xFFECF1F6),
    surfaceContainerHigh = Color(0xFFE6ECF2),
    surfaceContainerHighest = Color(0xFFE0E7EE),
    outline = Color(0xFF6B7A87),
    outlineVariant = Color(0xFFC0CBD5),
    inverseSurface = Color(0xFF27313A),
    inverseOnSurface = Color(0xFFEDF2F7)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF003252),
    primaryContainer = Color(0xFF004975),
    onPrimaryContainer = Color(0xFFD0E7FF),
    secondary = Color(0xFFB5C9DA),
    onSecondary = Color(0xFF1E3342),
    surface = Color(0xFF0F1419),
    onSurface = Color(0xFFE6EDF3),
    surfaceVariant = Color(0xFF202A33),
    onSurfaceVariant = Color(0xFFC2CFD9),
    background = Color(0xFF0F1419),
    onBackground = Color(0xFFE6EDF3),
    secondaryContainer = Color(0xFF33495A),
    onSecondaryContainer = Color(0xFFD3E3F0),
    surfaceContainerLow = Color(0xFF151C23),
    surfaceContainer = Color(0xFF1A222A),
    surfaceContainerHigh = Color(0xFF222C35),
    surfaceContainerHighest = Color(0xFF2C3741),
    outline = Color(0xFF8E9CA8),
    outlineVariant = Color(0xFF3D4852),
    inverseSurface = Color(0xFFE6EDF3),
    inverseOnSurface = Color(0xFF27313A)
)

data class RiskColors(
    val container: Color,
    val content: Color,
    val border: Color
)

@Composable
fun riskColorsFor(level: RiskLevel, darkTheme: Boolean = isSystemInDarkTheme()): RiskColors {
    return if (!darkTheme) {
        when (level) {
            RiskLevel.LOW -> RiskColors(
                container = Color(0xFFE6F4EA),
                content = Color(0xFF0D5224),
                border = Color(0xFF1E7E34)
            )
            RiskLevel.LOW_INTERMEDIATE -> RiskColors(
                container = Color(0xFFFFF4D6),
                content = Color(0xFF664400),
                border = Color(0xFFB37700)
            )
            RiskLevel.INTERMEDIATE_HIGH -> RiskColors(
                container = Color(0xFFFFE5D4),
                content = Color(0xFF7A2E00),
                border = Color(0xFFC94A00)
            )
            RiskLevel.HIGH -> RiskColors(
                container = Color(0xFFFDE8E8),
                content = Color(0xFF7F1212),
                border = Color(0xFFC62828)
            )
        }
    } else {
        when (level) {
            RiskLevel.LOW -> RiskColors(
                container = Color(0xFF123520),
                content = Color(0xFFA8E6BC),
                border = Color(0xFF4CAF50)
            )
            RiskLevel.LOW_INTERMEDIATE -> RiskColors(
                container = Color(0xFF3A2D0B),
                content = Color(0xFFFFE08A),
                border = Color(0xFFFFB300)
            )
            RiskLevel.INTERMEDIATE_HIGH -> RiskColors(
                container = Color(0xFF42210D),
                content = Color(0xFFFFC199),
                border = Color(0xFFFF7043)
            )
            RiskLevel.HIGH -> RiskColors(
                container = Color(0xFF451414),
                content = Color(0xFFFFB4B4),
                border = Color(0xFFEF5350)
            )
        }
    }
}

@Composable
fun ProfundTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

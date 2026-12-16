package com.profund.calculator.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.ProfundCalculator
import com.profund.calculator.domain.ProfundResult
import com.profund.calculator.domain.RiskLevel
import com.profund.calculator.ui.theme.riskColorsFor

@Composable
fun ResultCard(
    result: ProfundResult,
    onCopySummary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = riskColorsFor(result.riskLevel)
    val riskIcon: ImageVector = when (result.riskLevel) {
        RiskLevel.LOW -> Icons.Rounded.CheckCircle
        RiskLevel.LOW_INTERMEDIATE -> Icons.Rounded.Info
        RiskLevel.INTERMEDIATE_HIGH -> Icons.Rounded.Warning
        RiskLevel.HIGH -> Icons.Rounded.Error
    }

    val liveSummaryDescription =
        "Puntaje PROFUND: ${result.totalScore} de ${ProfundCalculator.MAX_SCORE} puntos. " +
            "${result.riskLevel.label} (${result.riskLevel.scoreRangeLabel}). " +
            "${result.setting.horizonLabel}: ${result.estimatedMortality}."

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = colors.container,
            contentColor = colors.content
        ),
        border = BorderStroke(1.5.dp, colors.border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics(mergeDescendants = true) {
                        liveRegion = LiveRegionMode.Polite
                        contentDescription = liveSummaryDescription
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = riskIcon,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "${result.riskLevel.label} (${result.riskLevel.scoreRangeLabel})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${result.setting.horizonLabel}: ${result.estimatedMortality}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${result.totalScore}",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "de ${ProfundCalculator.MAX_SCORE} pts",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = {
                    (result.totalScore.toFloat() / ProfundCalculator.MAX_SCORE).coerceIn(0f, 1f)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clearAndSetSemantics {},
                color = colors.border,
                trackColor = colors.border.copy(alpha = 0.22f),
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = colors.border.copy(alpha = 0.35f))
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = result.riskLevel.clinicalGuidance,
                style = MaterialTheme.typography.bodySmall
            )

            if (result.setting == CareSetting.PRIMARY_CARE) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Nota de calibración: en cohortes ambulatorias bajo gestión intensiva de casos, el puntaje puede sobreestimar la mortalidad observada.",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onCopySummary,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Copiar resumen clínico anónimo")
            }
        }
    }
}

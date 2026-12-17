package com.profund.calculator.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.profund.calculator.domain.AxisRiskTier
import com.profund.calculator.domain.JointGlobalRiskLevel
import com.profund.calculator.domain.JointMorbimortalityResult

@Composable
fun JointMorbimortalityCard(
    jointResult: JointMorbimortalityResult,
    modifier: Modifier = Modifier
) {
    val isHighRisk = jointResult.globalLevel == JointGlobalRiskLevel.HIGH ||
        jointResult.globalLevel == JointGlobalRiskLevel.CRITICAL

    val containerColor = when (jointResult.globalLevel) {
        JointGlobalRiskLevel.LOW -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
        JointGlobalRiskLevel.MODERATE -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
        JointGlobalRiskLevel.HIGH -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f)
        JointGlobalRiskLevel.CRITICAL -> MaterialTheme.colorScheme.errorContainer
    }
    val contentColor = when (jointResult.globalLevel) {
        JointGlobalRiskLevel.LOW -> MaterialTheme.colorScheme.onPrimaryContainer
        JointGlobalRiskLevel.MODERATE -> MaterialTheme.colorScheme.onSecondaryContainer
        JointGlobalRiskLevel.HIGH,
        JointGlobalRiskLevel.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer
    }
    val borderColor = if (isHighRisk) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
    val icon = when (jointResult.globalLevel) {
        JointGlobalRiskLevel.LOW -> Icons.Rounded.CheckCircle
        JointGlobalRiskLevel.MODERATE -> Icons.Rounded.Info
        JointGlobalRiskLevel.HIGH -> Icons.Rounded.Warning
        JointGlobalRiskLevel.CRITICAL -> Icons.Rounded.Error
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        border = BorderStroke(1.5.dp, borderColor),
        modifier = modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = false) {
                liveRegion = LiveRegionMode.Polite
            }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Cálculo Conjunto de Morbimortalidad",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = jointResult.globalLevel.label,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${jointResult.evaluatedDimensionsCount}/5 ejes",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = jointResult.globalLevel.guidance,
                style = MaterialTheme.typography.bodySmall
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color = borderColor.copy(alpha = 0.35f)
            )

            OutcomeAxisRow(
                title = "Mortalidad conjunta",
                tier = jointResult.mortalityTier,
                detail = jointResult.mortalitySummary
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutcomeAxisRow(
                title = "Morbilidad y reingresos",
                tier = jointResult.readmissionMorbidityTier,
                detail = jointResult.readmissionMorbiditySummary
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutcomeAxisRow(
                title = "Deterioro funcional y cuidados",
                tier = jointResult.functionalDependenceTier,
                detail = jointResult.functionalDependenceSummary
            )

            if (jointResult.categorySynergies.isNotEmpty()) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 10.dp),
                    color = borderColor.copy(alpha = 0.35f)
                )
                Text(
                    text = "Sinergias de categorías A–H detectadas:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                jointResult.categorySynergies.forEach { synergy ->
                    Text(
                        text = "• $synergy",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
            }

            if (jointResult.categoryFindings.isNotEmpty()) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 10.dp),
                    color = borderColor.copy(alpha = 0.35f)
                )
                Text(
                    text = "Morbimortalidad por categoría evaluada:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                jointResult.categoryFindings.forEach { finding ->
                    Text(
                        text = "• Cat. ${finding.category.code} (${finding.category.title}): ${finding.riskHighlight}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
            }

            if (jointResult.evidenceBasedPlan.isNotEmpty()) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 10.dp),
                    color = borderColor.copy(alpha = 0.35f)
                )
                Text(
                    text = "Plan sugerido por evidencia publicada:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                jointResult.evidenceBasedPlan.forEach { action ->
                    Text(
                        text = "• $action",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 3.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun OutcomeAxisRow(
    title: String,
    tier: AxisRiskTier,
    detail: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Riesgo ${tier.label}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = detail,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

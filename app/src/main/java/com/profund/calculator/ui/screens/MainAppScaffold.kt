package com.profund.calculator.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.profund.calculator.ui.AppTab
import com.profund.calculator.ui.ProfundViewModel
import com.profund.calculator.ui.components.BarthelSheet
import com.profund.calculator.ui.components.PluripathologySheet
import com.profund.calculator.ui.components.ScaleSheetHost
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScaffold(
    viewModel: ProfundViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "HIPP",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Herramienta Integral del Paciente pluripatológico",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.resetAll()
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Valoración reiniciada")
                            }
                        },
                        modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Reiniciar valoración"
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { tab ->
                    val selected = state.selectedTab == tab
                    val icon = when (tab) {
                        AppTab.PROFUND -> Icons.Rounded.Calculate
                        AppTab.SCALES -> Icons.Rounded.MedicalServices
                        AppTab.SUMMARY -> Icons.Rounded.Assessment
                        AppTab.EVIDENCE -> Icons.AutoMirrored.Outlined.MenuBook
                    }
                    NavigationBarItem(
                        selected = selected,
                        onClick = { viewModel.selectTab(tab) },
                        icon = {
                            if (tab == AppTab.SUMMARY && state.totalAlertCount > 0) {
                                BadgedBox(
                                    badge = { Badge { Text("${state.totalAlertCount}") } }
                                ) {
                                    Icon(imageVector = icon, contentDescription = null)
                                }
                            } else {
                                Icon(imageVector = icon, contentDescription = null)
                            }
                        },
                        label = { Text(text = tab.label) }
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (state.selectedTab) {
                AppTab.PROFUND -> ProfundTabContent(
                    state = state,
                    onSelectSetting = { viewModel.selectSetting(it) },
                    onOpenPluripathology = { viewModel.openPluripathologySheet() },
                    onToggleCriterion = { viewModel.toggleCriterion(it) },
                    onShowHelp = { viewModel.openHelp(it) },
                    onOpenBarthel = { viewModel.openBarthelSheet() },
                    onCopySummary = {
                        copyTextToClipboard(
                            context = context,
                            label = "Resumen Índice PROFUND",
                            text = viewModel.buildAnonymousSummary()
                        )
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Resumen PROFUND copiado al portapapeles")
                        }
                    },
                    onGoToRecommendedScales = {
                        viewModel.selectDimensionFilter(null)
                        if (!state.onlyRecommendedForSetting) {
                            viewModel.toggleOnlyRecommendedForSetting()
                        }
                        viewModel.selectTab(AppTab.SCALES)
                    },
                    onGoToSummary = { viewModel.selectTab(AppTab.SUMMARY) }
                )

                AppTab.SCALES -> ScalesCatalogScreen(
                    state = state,
                    onSelectDimension = { viewModel.selectDimensionFilter(it) },
                    onToggleOnlyRecommended = { viewModel.toggleOnlyRecommendedForSetting() },
                    onOpenScale = { viewModel.openScaleSheet(it) },
                    onOpenPluripathology = { viewModel.openPluripathologySheet() }
                )

                AppTab.SUMMARY -> SummaryScreen(
                    state = state,
                    onOpenScale = { viewModel.openScaleSheet(it) },
                    onCopyFullSummary = {
                        copyTextToClipboard(
                            context = context,
                            label = "Valoración Multidimensional HIPP",
                            text = viewModel.buildFullMultidimensionalSummary()
                        )
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Historia clínica multidimensional copiada")
                        }
                    },
                    onResetAll = {
                        viewModel.resetAll()
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Valoración reiniciada")
                        }
                    }
                )

                AppTab.EVIDENCE -> EvidenceScreen()
            }
        }
    }

    state.activeHelpCriterion?.let { criterion ->
        AlertDialog(
            onDismissRequest = { viewModel.dismissHelp() },
            title = { Text(text = "${criterion.title} (+${criterion.points} pts)") },
            text = { Text(text = criterion.clinicalDefinition) },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissHelp() }) {
                    Text("Entendido")
                }
            }
        )
    }

    if (state.showBarthelSheet) {
        BarthelSheet(
            selections = state.barthelSelections,
            onSelectOption = { activity, points ->
                viewModel.updateBarthelActivity(activity, points)
            },
            onReset = { viewModel.resetBarthel() },
            onApply = { viewModel.applyBarthelToProfund() },
            onDismiss = { viewModel.dismissBarthelSheet() }
        )
    }

    if (state.showPluripathologySheet) {
        PluripathologySheet(
            selectedCategories = state.draftPluripathologyCategories,
            onToggleCategory = { category ->
                viewModel.togglePluripathologyCategory(category)
            },
            onApply = { viewModel.applyPluripathologyAssessment() },
            onClear = { viewModel.clearPluripathologyAssessment() },
            onDismiss = { viewModel.dismissPluripathologySheet() }
        )
    }

    state.activeScaleSheet?.let { scaleId ->
        ScaleSheetHost(
            scaleId = scaleId,
            state = state,
            viewModel = viewModel
        )
    }
}

private fun copyTextToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
}

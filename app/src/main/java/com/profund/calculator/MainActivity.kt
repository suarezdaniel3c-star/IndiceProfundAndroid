package com.profund.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.profund.calculator.ui.screens.MainAppScaffold
import com.profund.calculator.ui.theme.ProfundTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfundTheme {
                MainAppScaffold()
            }
        }
    }
}

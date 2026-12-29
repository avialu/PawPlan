package com.avialu.pawplan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.avialu.pawplan.ui.navigation.AppRoot
import com.avialu.pawplan.ui.theme.PawPlanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PawPlanTheme {
                AppRoot()
            }
        }
    }
}

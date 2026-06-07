package com.ibnu.opentune

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ibnu.opentune.ui.screens.HomeScreen
import com.ibnu.opentune.ui.theme.OpenTuneTheme
import com.ibnu.opentune.viewmodel.MusicViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpenTuneTheme {
                val viewModel: MusicViewModel = viewModel()
                HomeScreen(viewModel = viewModel)
            }
        }
    }
}

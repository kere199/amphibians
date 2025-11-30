package com.example.amphibians.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.amphibians.AmphibiansApplication
import com.example.amphibians.AmphibiansViewModelFactory
import com.example.amphibians.ui.screens.AmphibiansViewModel
import com.example.amphibians.ui.screens.HomeScreen
import com.example.amphibians.ui.theme.AmphibiansTheme

@Composable
fun AmphibiansApp(modifier: Modifier = Modifier) {
    AmphibiansTheme {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val viewModel: AmphibiansViewModel = viewModel(
                factory = AmphibiansViewModelFactory(
                    (LocalContext.current.applicationContext as AmphibiansApplication).container.amphibiansRepository
                )
            )

            HomeScreen(
                amphibiansUiState = viewModel.uiState,
                retryAction = viewModel::getAmphibians
            )
        }
    }
}
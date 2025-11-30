package com.example.amphibians

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.amphibians.data.AmphibiansRepository
import com.example.amphibians.ui.screens.AmphibiansViewModel

class AmphibiansViewModelFactory(
    private val amphibiansRepository: AmphibiansRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AmphibiansViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AmphibiansViewModel(amphibiansRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
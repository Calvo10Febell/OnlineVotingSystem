package com.example.onlinevotingsystem

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// Factory to correctly create the VotingViewModel with the repository dependency
class VotingViewModelFactory(private val repository: VotingRepository) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VotingViewModel::class.java)) {
            // Check if the requested ViewModel is VotingViewModel
            return VotingViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
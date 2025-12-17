package com.example.onlinevotingsystem

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VotingViewModel(private val repository: VotingRepository) : ViewModel() {

    // LiveData for the list of languages (observed by MainActivity)
    private val _languages = MutableLiveData<List<ProgrammingLanguage>>()
    val languages: LiveData<List<ProgrammingLanguage>> = _languages

    // StateFlow for the user's currently voted language ID
    private val _userVotedLanguageId = MutableStateFlow<String?>(null)
    val userVotedLanguageId: StateFlow<String?> = _userVotedLanguageId.asStateFlow()

    // LiveData for showing status messages (e.g., vote successful)
    private val _message = MutableLiveData<String?>()
    val message: LiveData<String?> = _message

    init {
        fetchLanguages()
        fetchUserVoteStatus()
    }

    private fun fetchLanguages() {
        // Implementation needed to fetch languages from Firestore
        // For now, use dummy data until Firestore logic is added to the repository
        _languages.value = listOf(
            ProgrammingLanguage("kotlin", "Kotlin", 10),
            ProgrammingLanguage("java", "Java", 5),
            ProgrammingLanguage("python", "Python", 8)
        )
    }

    private fun fetchUserVoteStatus() {
        // Implementation needed to fetch vote status from the repository
        // For now, default to no vote
        viewModelScope.launch {
            // Placeholder: When repository function is ready, call it here
            // _userVotedLanguageId.value = repository.getCurrentUserVote()
            _userVotedLanguageId.value = null // Simulates no vote initially
        }
    }

    fun castVote(language: ProgrammingLanguage) {
        viewModelScope.launch {
            // Placeholder for vote logic
            _userVotedLanguageId.value = language.id
            _message.value = "Vote cast for ${language.name}!"
            // After casting vote, refresh language list (fetchLanguages())
        }
    }

    fun logout() {
        repository.logout()
    }

    fun clearMessage() {
        _message.value = null
    }
}
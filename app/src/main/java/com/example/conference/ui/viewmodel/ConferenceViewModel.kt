package com.example.conference.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.conference.data.Conference
import com.example.conference.data.repository.ConferenceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ConferenceUiState(
    val conferences: List<Conference> = emptyList(),
    val selectedConference: Conference? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class ConferenceViewModel(
    private val repository: ConferenceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConferenceUiState())
    val uiState: StateFlow<ConferenceUiState> = _uiState.asStateFlow()

    fun loadConferences() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                repository.getConferences().collect { conferences ->
                    _uiState.value = _uiState.value.copy(
                        conferences = conferences,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Ошибка загрузки конференций"
                )
            }
        }
    }

    fun loadConferenceById(id: String) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                repository.getConferenceById(id).collect { conference ->
                    _uiState.value = _uiState.value.copy(
                        selectedConference = conference,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Ошибка загрузки конференции"
                )
            }
        }
    }
}
package com.alanturing.lookeo_movil.features.settings.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.features.auth.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userRepository: UserRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingUiState())
    val uiState: StateFlow<SettingUiState> = _uiState.asStateFlow()

    val valueUser = userRepository.observeUser()

    init {
        refreshUser()

        viewModelScope.launch {
            userRepository.observeUser().collect { currentUser ->
                if (currentUser != null) {
                    _uiState.update { state ->
                        state.copy(
                            name = if (state.name.isBlank()) currentUser.name else state.name,
                            email = if (state.email.isBlank()) currentUser.email else state.email
                        )
                    }
                }
            }
        }
    }

    fun refreshUser() {
        viewModelScope.launch {
            userRepository.refreshUser()
        }
    }

    fun saveProfile(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val currentUser = userRepository.observeUser().firstOrNull()
            if (currentUser != null) {
                val result = userRepository.updateUser(
                    name = _uiState.value.name,
                    email = _uiState.value.email,
                    imageUrl = currentUser.imageUrl
                )
                if (result.isSuccess) {
                    onSuccess()
                }
            }
        }
    }

    fun onTemaChanged(tema: String) {
        _uiState.update { it.copy(tema = tema) }
    }

    fun onNotificacionesChanged(notificaciones: String) {
        _uiState.update { it.copy(notificaciones = notificaciones) }
    }

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }
}

data class SettingUiState(
    val tema: String = "Oscuro",
    val notificaciones: String = "Todas",
    val name: String = "",
    val email: String = "",
)

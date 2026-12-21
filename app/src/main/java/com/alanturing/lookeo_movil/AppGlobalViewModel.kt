package com.alanturing.lookeo_movil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class AppGlobalViewModel @Inject constructor(): ViewModel() {

    private val _uiState: MutableStateFlow<AppUiState> = MutableStateFlow(AppUiState.Loading)

    val uiState: StateFlow<AppUiState> = _uiState

    init {

        viewModelScope.launch {
            _uiState.value = AppUiState.Loaded(false)
            delay(1_000L)
            _uiState.value = AppUiState.Loaded(true)

        }
    }
}

sealed class AppUiState {
    object Loading: AppUiState()
    data class Loaded(val darkMode:Boolean): AppUiState()
}
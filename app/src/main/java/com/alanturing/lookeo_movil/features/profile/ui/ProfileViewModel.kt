package com.alanturing.lookeo_movil.features.profile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.features.auth.data.local.datasource.TokenLocalDataSource
import com.alanturing.lookeo_movil.features.auth.data.repository.UserRepository
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenDataSource: TokenLocalDataSource,
    private val userRepository: UserRepository,
    private val itemRepository: ItemRepository,
) : ViewModel(){

    val valueUser = userRepository.observeUser()
    val items = itemRepository.observeItems()

    init {
        refreshUser()
    }

    fun refreshUser() {
        viewModelScope.launch {
            userRepository.refreshUser()
        }
    }

    fun logout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            tokenDataSource.clearToken()
            onSuccess()
        }
    }
}
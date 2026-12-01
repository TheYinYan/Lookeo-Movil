package com.alanturing.lookeo_movil.features.profile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.features.auth.data.local.datasource.TokenLocalDataSource
import com.alanturing.lookeo_movil.features.auth.data.local.datasource.TokenLocalDataSourceImpl
import com.alanturing.lookeo_movil.features.auth.data.local.datasource.UserLocalDBDatasource
import com.alanturing.lookeo_movil.features.auth.data.local.datasource.UserLocalDataSource
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenDataSource: TokenLocalDataSource,
    private val userLocalDataSource: UserLocalDataSource,
    private val itemRepository: ItemRepository,
) : ViewModel(){

    val valueUser = userLocalDataSource.observeUser()
    val items = itemRepository.observeItems()

    fun logout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            tokenDataSource.clearToken()
            onSuccess()
        }
    }
}
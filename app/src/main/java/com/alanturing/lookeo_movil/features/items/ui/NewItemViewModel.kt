package com.alanturing.lookeo_movil.features.items.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class NewItemViewModel @Inject constructor(
    private val itemRepository: ItemRepository
) : ViewModel(){
    private val _uiState = MutableStateFlow(NewItemUiState())
    val uiState: StateFlow<NewItemUiState> = _uiState.asStateFlow()

    val tiposPorCategoria = mapOf(
        "Parte superior" to listOf("Camisa", "Camiseta", "Chaqueta", "Sudadera"),
        "Parte inferior" to listOf("Pantalón", "Jeans", "Falda"),
        "Calzado" to listOf("Zapatos", "Zapatillas", "Botas"),
        "Complementos" to listOf("Abrigo", "Bolso", "Cinturón", "Gorra")
    )

    fun onTipoChanged(newTipo: String) {
        _uiState.update { it.copy(tipo = newTipo, errorMessage = null) }
    }

    fun onCategoryChanged(newCategory: String) {
        _uiState.update { it.copy(category = newCategory,tipo = "",errorMessage = null) }
    }

    fun onColorChanged(newColor: String){
        _uiState.update { it.copy(color = newColor, errorMessage = null) }
    }

    fun onTemporadaChanged(newTemporada: String){
        _uiState.update { it.copy(temporada = newTemporada, errorMessage = null) }
    }

    fun onOcasionChanged(newOcasion: String){
        _uiState.update { it.copy(ocasion = newOcasion, errorMessage = null) }
    }

    fun onNotasChanged(newNotas: String){
        _uiState.update { it.copy(notas = newNotas, errorMessage = null) }
    }

    fun onFavoriteChanged(newFavorite: Boolean) {
        _uiState.update { it.copy(favorite = newFavorite, errorMessage = null) }
    }

    fun saveItem() {
        val current = _uiState.value
        if (current.isLoading) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = itemRepository.createItem(
                tipo = current.tipo,
                category = current.category,
                color = current.color,
                temporada = current.temporada,
                ocasion = current.ocasion,
                notas = current.notas.trim(),
                imageUrl = current.imageUrl,
                favorite = current.favorite,
            )

            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Error al guardar la prenda",
                        )
                    }
                },
            )
        }
    }
    fun resetSuccessState() {
        _uiState.update { it.copy(isSuccess = false) }
    }
}

data class NewItemUiState(
    val tipo: String = "Selecciona",
    val category: String = "",
    val color: String = "Selecciona",
    val temporada: String = "Selecciona",
    val ocasion: String = "Selecciona",
    val notas: String = "",
    val imageUrl: String? = "https://images.unsplash.com/photo-1782227286076-4f5153a8cdac?q=80&w=870&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
    val favorite: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
)
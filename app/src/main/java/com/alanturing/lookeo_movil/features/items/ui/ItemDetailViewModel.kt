package com.alanturing.lookeo_movil.features.items.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.alanturing.lookeo_movil.core.navigation.Routes
import com.alanturing.lookeo_movil.features.items.data.model.Item
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ItemDetailUiState(
	val itemId: Int = 0,
	val userId: Int = 0,
	val tipo: String = "",
	val category: String = "",
	val color: String = "",
	val temporada: String = "",
	val ocasion: String = "",
	val notas: String = "",
	val imageUrl: String? = null,
	val favorite: Boolean = false,
	val createdAt: Long = 0L,
	val isLoading: Boolean = false,
	val isLoaded: Boolean = false,
	val errorMessage: String? = null,
	val isSuccess: Boolean = false,
)

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
	private val itemRepository: ItemRepository,
	savedStateHandle: SavedStateHandle,
) : ViewModel() {

	private val route = savedStateHandle.toRoute<Routes.DetailItem>()
	private val itemId: Int = route.itemId.toIntOrNull() ?: 0

	private val _uiState = MutableStateFlow(ItemDetailUiState(itemId = itemId))
	val uiState: StateFlow<ItemDetailUiState> = _uiState.asStateFlow()

	val tiposPorCategoria = mapOf(
		"Parte superior" to listOf("Camisa", "Camiseta", "Chaqueta", "Sudadera"),
		"Parte inferior" to listOf("Pantalón", "Jeans", "Falda"),
		"Calzado" to listOf("Zapatos", "Zapatillas", "Botas"),
		"Complementos" to listOf("Abrigo", "Bolso", "Cinturón", "Gorra")
	)

	init {
	if (itemId > 0) {
		viewModelScope.launch {
			val item = itemRepository.observeItem(itemId).firstOrNull()
			if (item != null) {
				_uiState.update {
					it.copy(
						userId = item.userId,
						tipo = item.tipo,
						category = item.category,
						color = item.color,
						temporada = item.temporada,
						ocasion = item.ocasion,
						notas = item.notas,
						imageUrl = item.imageUrl,
						favorite = item.favorite,
						createdAt = item.createdAt,
						isLoaded = true,
					)
				}
			} else {
				_uiState.update { it.copy(errorMessage = "Prenda no encontrada") }
			}
		}
	} else {
		_uiState.update { it.copy(errorMessage = "Prenda no válida") }
	}
}

	fun deleteItem(onSuccess: () -> Unit = {}) {
		val current = _uiState.value
		if (current.isLoading || !current.isLoaded) return

		viewModelScope.launch {
			_uiState.update { it.copy(isLoading = true, errorMessage = null) }

			itemRepository.deleteItem(current.itemId).fold(
				onSuccess = {
					_uiState.update { it.copy(isLoading = false, isSuccess = true) }
					onSuccess()
				},
				onFailure = { error ->
					_uiState.update {
						it.copy(
							isLoading = false,
							errorMessage = error.message ?: "Error al eliminar la prenda",
						)
					}
				},
			)
		}
	}

	fun onFavoriteChanged() {
		_uiState.update { it.copy(favorite = !it.favorite, errorMessage = null) }
	}

	fun onTipoChanged(value: String) {
		_uiState.update { it.copy(tipo = value, errorMessage = null) }
	}

	fun onCategoryChanged(value: String) {
		_uiState.update { it.copy(category = value, tipo = "", errorMessage = null) }
	}

	fun onColorChanged(value: String) {
		_uiState.update { it.copy(color = value, errorMessage = null) }
	}

	fun onTemporadaChanged(value: String) {
		_uiState.update { it.copy(temporada = value, errorMessage = null) }
	}

	fun onOcasionChanged(value: String) {
		_uiState.update { it.copy(ocasion = value, errorMessage = null) }
	}

	fun onNotasChanged(value: String) {
		_uiState.update { it.copy(notas = value, errorMessage = null) }
	}

	fun saveItem() {
		val current = _uiState.value
		
		if (current.isLoading || !current.isLoaded) return

		viewModelScope.launch {
			_uiState.update { it.copy(isLoading = true, errorMessage = null) }

			val item = Item(
				id = current.itemId,
				userId = current.userId,
				tipo = current.tipo,
				category = current.category,
				color = current.color,
				temporada = current.temporada,
				ocasion = current.ocasion,
				notas = current.notas.trim(),
				imageUrl = current.imageUrl,
				favorite = current.favorite,
				createdAt = current.createdAt,
			)

			itemRepository.updateItem(item).fold(
				onSuccess = {
					_uiState.update { it.copy(isLoading = false, isSuccess= true) }
				},
				onFailure = { error ->
					_uiState.update {
						it.copy(
							isLoading = false,
							errorMessage = error.message ?: "Error al actualizar la prenda",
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
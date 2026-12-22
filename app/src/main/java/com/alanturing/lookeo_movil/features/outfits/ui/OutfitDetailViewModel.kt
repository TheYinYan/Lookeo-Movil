package com.alanturing.lookeo_movil.features.outfits.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.alanturing.lookeo_movil.core.navigation.Routes
import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.items.data.model.Item
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import com.alanturing.lookeo_movil.features.outfits.data.repository.OutfitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OutfitDetailUiState(
    val outfitId: Int = 0,
	val userId: Int = 0,
    val createdAt: Long = 0L,
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
    val name: String = "",
    val description: String = "",
    val season: String = "Selecciona",
    val style: String = "Selecciona",
    val favorite: Boolean = false,
    val imageUrl: String? = null,
    val selectedItemIds: List<Int> = emptyList(),
    val isLoading: Boolean = false,
    val isLoaded: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
)

@HiltViewModel
class OutfitDetailViewModel @Inject constructor(
	private val outfitRepository: OutfitRepository,
	itemRepository: ItemRepository,
	savedStateHandle: SavedStateHandle,
) : ViewModel() {

	private val route = savedStateHandle.toRoute<Routes.DetailOutfit>()
	private val outfitId: Int = route.outfitId.toIntOrNull() ?: 0

	private val _uiState = MutableStateFlow(OutfitDetailUiState(outfitId = outfitId))
	val uiState: StateFlow<OutfitDetailUiState> = _uiState.asStateFlow()

	val items: StateFlow<List<Item>> =
		itemRepository.observeItems()
			.map { wardrobe -> wardrobe.filter { it.id > 0 } }
			.stateIn(
				scope = viewModelScope,
				started = SharingStarted.WhileSubscribed(5000),
				initialValue = emptyList(),
			)

	init {
		if (outfitId != 0) {
			viewModelScope.launch {
				val outfit = outfitRepository.observeOutfit(outfitId).firstOrNull()
				if (outfit != null) {
					_uiState.update {
						it.copy(
							userId = outfit.userId,
                            createdAt = outfit.createdAt,
                            syncStatus = outfit.syncStatus,
							name = outfit.name,
                            description = outfit.description,
                            season = outfit.season,
                            style = outfit.style,
                            favorite = outfit.favorite,
                            imageUrl = outfit.imageUrl,
                            selectedItemIds = outfit.itemIds,
                            isLoaded = true,
						)
					}
				} else {
					_uiState.update { it.copy(errorMessage = "Outfit no encontrado") }
				}
			}
		} else {
			_uiState.update { it.copy(errorMessage = "Outfit no encontrado") }
		}
	}

	fun onNameChanged(value: String) {
		_uiState.update { it.copy(name = value, errorMessage = null) }
	}

	fun onDescriptionChanged(value: String) {
		_uiState.update { it.copy(description = value, errorMessage = null) }
	}

	fun onSeasonChanged(value: String) {
		_uiState.update { it.copy(season = value, errorMessage = null) }
	}

	fun onStyleChanged(value: String) {
		_uiState.update { it.copy(style = value, errorMessage = null) }
	}

	fun onFavoriteChanged() {
		_uiState.update { it.copy(favorite = !it.favorite, errorMessage = null) }
	}

	fun onItemToggled(item: Item) {
		if (item.id <= 0) {
			_uiState.update {
				it.copy(errorMessage = "Esta prenda aún no se puede añadir. Inténtalo de nuevo en un momento.")
			}
			return
		}

		val currentIds = _uiState.value.selectedItemIds

		if (item.id in currentIds) {
			_uiState.update {
				it.copy(
					selectedItemIds = currentIds - item.id,
					errorMessage = null,
				)
			}
			return
		}

		val selectedItems = items.value.filter { it.id in currentIds }
		val sameCategory = selectedItems.find { it.category == item.category }
		val withoutSameCategory =
			if (sameCategory != null) currentIds - sameCategory.id else currentIds

		_uiState.update {
			it.copy(
				selectedItemIds = withoutSameCategory + item.id,
				errorMessage = null,
			)
		}
	}

	fun onItemSelected(item: Item) {
		if (item.id <= 0) {
			_uiState.update {
				it.copy(errorMessage = "Esta prenda aún no se puede añadir. Inténtalo de nuevo en un momento.")
			}
			return
		}

		val currentIds = _uiState.value.selectedItemIds
		val selectedItems = items.value.filter { it.id in currentIds }
		val sameCategory = selectedItems.find { it.category == item.category }
		val withoutSameCategory =
			if (sameCategory != null) currentIds - sameCategory.id else currentIds

		_uiState.update {
			it.copy(
				selectedItemIds = withoutSameCategory + item.id,
				errorMessage = null,
			)
		}
	}

	fun saveOutfit() {
		val current = _uiState.value
		if (current.isLoading || !current.isLoaded) return

		if (current.name.isBlank()) {
			_uiState.update { it.copy(errorMessage = "El nombre es obligatorio") }
			return
		}
		if (current.season == "Selecciona") {
			_uiState.update { it.copy(errorMessage = "Elige una temporada") }
			return
		}
		if (current.style == "Selecciona") {
			_uiState.update { it.copy(errorMessage = "Elige un estilo") }
			return
		}

		val selectedItems = items.value.filter { it.id in current.selectedItemIds }
		val categories = selectedItems.map { it.category }.toSet()
		val hasRequired =
			"Parte superior" in categories &&
				"Parte inferior" in categories &&
				"Calzado" in categories

		if (!hasRequired) {
			_uiState.update {
				it.copy(errorMessage = "Elige parte superior, parte inferior y calzado")
			}
			return
		}

		viewModelScope.launch {
			_uiState.update { it.copy(isLoading = true, errorMessage = null) }

			val outfit = Outfit(
				id = current.outfitId,
				userId = current.userId,
				name = current.name.trim(),
				description = current.description.trim(),
				season = current.season,
				style = current.style,
				favorite = current.favorite,
				imageUrl = current.imageUrl,
				createdAt = current.createdAt,
				itemIds = current.selectedItemIds,
				syncStatus = current.syncStatus,
			)

			outfitRepository.updateOutfit(outfit).fold(
				onSuccess = {
					_uiState.update { it.copy(isLoading = false, isSuccess = true) }
				},
				onFailure = { error ->
					_uiState.update {
						it.copy(
							isLoading = false,
							errorMessage = error.message ?: "Error al guardar el outfit",
						)
					}
				},
			)
		}
	}

	fun deleteOutfit() {
		val current = _uiState.value
		if (current.isLoading || !current.isLoaded) return

		viewModelScope.launch {
			_uiState.update { it.copy(isLoading = true, errorMessage = null) }

			outfitRepository.deleteOutfit(current.outfitId).fold(
				onSuccess = {
					_uiState.update { it.copy(isLoading = false, isSuccess = true) }
				},
				onFailure = { error ->
					_uiState.update {
						it.copy(
							isLoading = false,
							errorMessage = error.message ?: "Error al borrar el outfit",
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
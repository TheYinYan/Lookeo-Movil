package com.alanturing.lookeo_movil.features.outfits.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.core.data.network.NetworkMonitor
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.outfits.data.repository.OutfitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OutfitsViewModel @Inject constructor(
	private val outfitRepository: OutfitRepository,
	networkMonitor: NetworkMonitor,
) : ViewModel() {

	private val _searchQuery = MutableStateFlow("")
	val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

	private val _selectedStyle = MutableStateFlow("Todos")
	val selectedStyle: StateFlow<String> = _selectedStyle.asStateFlow()

	val outfits: StateFlow<List<Outfit>> =
		combine(
			outfitRepository.observeOutfits(),
			_searchQuery,
			_selectedStyle,
		) { outfits, query, selectedStyle ->
			outfits.filter { outfit ->
				val matchesQuery =
					query.isBlank() || outfit.name.contains(query, ignoreCase = true)

				val matchesStyle =
					selectedStyle == "Todos" ||
						outfit.style.contains(selectedStyle, ignoreCase = true)

				matchesQuery && matchesStyle
			}
		}.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000),
			initialValue = emptyList(),
		)

	init {
		refreshOutfits()

		viewModelScope.launch {
			networkMonitor.isOnLine.collect { online ->
				if (online) {
					outfitRepository.syncPending()
				}
			}
		}
	}

	fun refreshOutfits() {
		viewModelScope.launch {
			outfitRepository.syncPending()
			outfitRepository.refresh()
		}
	}

	fun onFavoriteChanged(outfit: Outfit) {
		viewModelScope.launch {
			val updated = outfit.copy(favorite = !outfit.favorite)
			outfitRepository.updateOutfit(updated)
		}
	}

	fun onSearchQueryChanged(query: String) {
		_searchQuery.value = query
	}

	fun onStyleSelected(style: String) {
		_selectedStyle.value = style
	}
}
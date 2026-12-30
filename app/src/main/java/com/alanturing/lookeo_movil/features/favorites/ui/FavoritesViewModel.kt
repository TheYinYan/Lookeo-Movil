package com.alanturing.lookeo_movil.features.favorites.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.core.data.network.NetworkMonitor
import com.alanturing.lookeo_movil.features.items.data.model.Item
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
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
class FavoritesViewModel @Inject constructor(
	private val itemRepository: ItemRepository,
	private val outfitRepository: OutfitRepository,
	networkMonitor: NetworkMonitor,
) : ViewModel() {

	private val _searchQuery = MutableStateFlow("")
	val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

	fun onSearchQueryChanged(query: String) {
		_searchQuery.value = query
	}

	init {
		refreshFavorites()

		viewModelScope.launch {
			networkMonitor.isOnLine.collect { online ->
				if (online) {
					itemRepository.syncPending()
					outfitRepository.syncPending()
				}
			}
		}
	}

	fun refreshFavorites() {
		viewModelScope.launch {
			itemRepository.syncPending()
			outfitRepository.syncPending()
			itemRepository.refresh()
			outfitRepository.refresh()
		}
	}

	val items : StateFlow<List<Item>> =
	itemRepository.observeItems()
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000),
			initialValue = emptyList(),
		)

	val favoriteItems: StateFlow<List<Item>> =
		combine(itemRepository.observeItems(), _searchQuery) { items, query -> 
			items.filter { item ->
				item.favorite &&
					item.id > 0 &&
					(
						query.isBlank() ||
							item.tipo.contains(query, ignoreCase = true) ||
							item.color.contains(query, ignoreCase = true) ||
							item.category.contains(query, ignoreCase = true)
					)
			}
		}.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000),
			initialValue = emptyList(),
		)

	val favoriteOutfits: StateFlow<List<Outfit>> =
		combine(outfitRepository.observeOutfits(), _searchQuery) { outfits, query ->
			outfits.filter { outfit ->
				outfit.favorite &&
					(
						query.isBlank() ||
							outfit.name.contains(query, ignoreCase = true) ||
							outfit.style.contains(query, ignoreCase = true)
					)
			}
		}.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000),
			initialValue = emptyList(),
		)

	fun onFavoriteItemChanged(item: Item) {
		viewModelScope.launch {
			val updatedItem = item.copy(favorite = !item.favorite)
			itemRepository.updateItem(updatedItem)
		}
	}

	fun onFavoriteOutfitChanged(outfit: Outfit) {
		viewModelScope.launch {
			val updatedOutfit = outfit.copy(favorite = !outfit.favorite)
			outfitRepository.updateOutfit(updatedOutfit)
		}
	}
}

package com.alanturing.lookeo_movil.features.favorites.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanturing.lookeo_movil.features.items.data.model.Item
import com.alanturing.lookeo_movil.features.items.data.repository.ItemRepository
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.outfits.data.repository.OutfitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
	itemRepository: ItemRepository,
	outfitRepository: OutfitRepository,
) : ViewModel() {

	val favoriteItems: StateFlow<List<Item>> =
		itemRepository.observeItems()
			.map { items -> items.filter { it.favorite && it.id > 0 } }
			.stateIn(
				scope = viewModelScope,
				started = SharingStarted.WhileSubscribed(5000),
				initialValue = emptyList(),
			)

	val favoriteOutfits: StateFlow<List<Outfit>> =
		outfitRepository.observeOutfits()
			.map { outfits -> outfits.filter { it.favorite } }
			.stateIn(
				scope = viewModelScope,
				started = SharingStarted.WhileSubscribed(5000),
				initialValue = emptyList(),
			)
}
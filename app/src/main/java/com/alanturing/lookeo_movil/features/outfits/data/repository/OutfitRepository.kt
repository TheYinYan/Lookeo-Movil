package com.alanturing.lookeo_movil.features.outfits.data.repository

import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import kotlinx.coroutines.flow.Flow

interface OutfitRepository {

    fun observeOutfits(): Flow<List<Outfit>>
    fun observeOutfit(id: Int): Flow<Outfit?>

    suspend fun createOutfit(
		name: String,
        description: String = "",
        season: String,
        style: String,
        itemIds: List<Int>,
        favorite: Boolean = false,
		imageUrl: String? = null,
    ): Result<Outfit>

    suspend fun updateOutfit(outfit: Outfit): Result<Outfit>
	suspend fun deleteOutfit(id: Int): Result<Unit>
    suspend fun refresh(): Result<Unit>
    suspend fun syncPending(): Result<Unit>
}
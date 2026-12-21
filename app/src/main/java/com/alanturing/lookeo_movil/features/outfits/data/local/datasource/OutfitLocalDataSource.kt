package com.alanturing.lookeo_movil.features.outfits.data.local.datasource

import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import kotlinx.coroutines.flow.Flow

interface OutfitLocalDataSource {

    fun observeOutfitsByUser(userId: Int): Flow<List<Outfit>>

    fun observeOutfitById(id: Int): Flow<Outfit?>

    suspend fun saveOutfit(outfit: Outfit)

    suspend fun saveOutfits(outfits: List<Outfit>)

    suspend fun clearOutfitsByUser(userId: Int)

    suspend fun deleteOutfitById(id: Int)

	suspend fun getPendingOutfits(): List<Outfit>

	suspend fun clearSyncedOutfitsByUser(userId: Int)
}

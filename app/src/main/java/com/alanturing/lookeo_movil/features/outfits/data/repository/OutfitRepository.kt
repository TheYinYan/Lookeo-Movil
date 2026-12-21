package com.alanturing.lookeo_movil.features.outfits.data.repository

import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import kotlinx.coroutines.flow.Flow

interface OutfitRepository {

    fun observeOutfits(): Flow<List<Outfit>>

    fun observeOutfit(id: Int): Flow<Outfit?>

    suspend fun createOutfit(

    ): Result<Outfit>

    suspend fun updateOutfit(outfit: Outfit): Result<Outfit>

    suspend fun refresh(): Result<Unit>

    suspend fun syncPending(): Result<Unit>
}
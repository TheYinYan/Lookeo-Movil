package com.alanturing.lookeo_movil.features.outfits.data.remote

import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.outfits.data.remote.model.CreateOutfitBody

interface OutfitRemoteDataSource {
    suspend fun getMyOutfits(): Result<List<Outfit>>
	suspend fun getOutfit(id: Int): Result<Outfit>
    suspend fun createOutfit(body: CreateOutfitBody): Result<Outfit>
    suspend fun updateOutfit(id: Int, body: CreateOutfitBody): Result<Outfit>
	suspend fun deleteOutfit(id: Int): Result<Unit>
}
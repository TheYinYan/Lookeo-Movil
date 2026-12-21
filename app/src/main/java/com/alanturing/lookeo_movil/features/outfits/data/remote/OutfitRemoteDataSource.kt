package com.alanturing.lookeo_movil.features.outfits.data.remote

import com.alanturing.lookeo_movil.features.items.data.model.Item
import com.alanturing.lookeo_movil.features.items.data.remote.model.CreateItemBody

interface OutfitRemoteDataSource {
    suspend fun getMyOutfits(): Result<List<Outfit>>
    suspend fun createOutfit(body: CreateOutfitBody): Result<Outfit>
    suspend fun updateOutfit(id: Int, body: CreateOutfitBody): Result<Outfit>
}
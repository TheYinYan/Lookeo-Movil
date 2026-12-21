package com.alanturing.lookeo_movil.features.outfits.data.remote

import com.alanturing.lookeo_movil.core.data.remote.LookeoApi
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.items.data.remote.model.toModel
import javax.inject.Inject

class OutfitRemoteDataSourceImpl @Inject constructor(
    private val api: LookeoApi,
) : OutfitRemoteDataSource {

    override suspend fun getMyOutfits(): Result<List<Outfits>> {
        return try {
            val response = api.getMyOutfits()
            if (response.isSuccessful) {
                val outfits = response.body()?.map { it.toModel() }.orEmpty()
                Result.success(outfits)
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }



}
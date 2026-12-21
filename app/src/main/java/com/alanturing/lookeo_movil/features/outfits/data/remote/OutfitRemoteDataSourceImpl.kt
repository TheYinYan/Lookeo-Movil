package com.alanturing.lookeo_movil.features.outfits.data.remote

import com.alanturing.lookeo_movil.core.data.remote.LookeoApi
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.outfits.data.remote.model.CreateOutfitBody
import com.alanturing.lookeo_movil.features.outfits.data.remote.model.toModel
import javax.inject.Inject

class OutfitRemoteDataSourceImpl @Inject constructor(
    private val api: LookeoApi,
) : OutfitRemoteDataSource {

    override suspend fun getMyOutfits(): Result<List<Outfit>> {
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

	override suspend fun getOutfit(id: Int): Result<Outfit> {
        return try {
            val response = api.getOutfitById(id)
			val outfit = response.body()
            if (response.isSuccessful && outfit != null) {
                Result.success(outfit.toModel())
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

	override suspend fun createOutfit(body: CreateOutfitBody): Result<Outfit> {
        return try {
            val response = api.createOutfit(body)
            val created = response.body()
            if (response.isSuccessful && created != null) {
                Result.success(created.toModel())
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateOutfit(id: Int, body: CreateOutfitBody): Result<Outfit> {
        return try {
            val response = api.updateOutfit(id, body)
            val created = response.body()
            if (response.isSuccessful && created != null) {
                Result.success(created.toModel())
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

	override suspend fun deleteOutfit(id: Int): Result<Unit> {
		return try {
			val response = api.deleteOutfitById(id)
			if (response.isSuccessful) {
				Result.success(Unit)
			} else {
				val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
				Result.failure(Exception("Error ${response.code()}: $errorDetail"))
			}
		} catch (e: Exception) {
			Result.failure(e)
		}
	}

}
package com.alanturing.lookeo_movil.features.outfits.data.remote

import com.alanturing.lookeo_movil.features.outfits.data.remote.model.CreateOutfitBody
import com.alanturing.lookeo_movil.features.outfits.data.remote.model.OutfitResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface LookeoOutfitsApi {

    @GET("api/outfits")
    suspend fun getMyOutfits(): Response<List<OutfitResponse>>

	@GET("api/outfits/{id}")
    suspend fun getOutfitById(
		@Path("id") id: Int,
	): Response<OutfitResponse>

    @POST("api/outfits")
    suspend fun createOutfit(@Body body: CreateOutfitBody): Response<OutfitResponse>

    @PUT("api/outfits/{id}")
    suspend fun updateOutfit(
        @Path("id") id: Int,
        @Body body: CreateOutfitBody,
    ): Response<OutfitResponse>

	@DELETE("api/outfits/{id}")
    suspend fun deleteOutfitById(
		@Path("id") id: Int,
	): Response<Unit>

}
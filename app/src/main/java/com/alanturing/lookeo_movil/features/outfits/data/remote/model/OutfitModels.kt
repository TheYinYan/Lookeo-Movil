package com.alanturing.lookeo_movil.features.outfits.data.remote.model

import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.google.gson.annotations.SerializedName
import kotlin.Int

data class CreateOutfitBody(
    val name: String,
    val description: String = "",
    val season: String,
    val style: String,
    val favorite: Boolean = false,
    val imageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val itemIds: List<Int> = emptyList(),
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
)

data class OutfitResponse(
    val id: Int,
    @SerializedName("userId", alternate = ["user_id"])
    val userId: Int = 0,
    val name: String,
    val description: String = "",
    val season: String,
    val style: String,
    val favorite: Boolean = false,
    val imageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val itemIds: List<Int> = emptyList(),
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
)

fun OutfitResponse.toModel(): Outfit = Outfit(
    id = id,
    userId = userId,
    name = name,
    description = description,
    season = season.joinToString(", "),
    style = style,
    favorite = favorite,
    imageUrl = imageUrl.firstOrNull(),
    createdAt = System.currentTimeMillis(),
    itemsIds =

)
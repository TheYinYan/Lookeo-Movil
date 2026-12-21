package com.alanturing.lookeo_movil.features.outfits.data.remote.model

import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit

data class CreateOutfitBody(
    val name: String,
    val description: String? = null,
    val season: List<String>,
    val style: List<String>,
    val favorite: Boolean = false,
    val imageUrl: String? = null,
    val itemIds: List<Int>,
)

data class OutfitItemResponse(
	val id: Int,
	val position: Int = 0,
)

data class OutfitResponse(
    val id: Int,
    val name: String,
    val description: String? = null,
    val season: List<String> = emptyList(),
    val style: List<String> = emptyList(),
    val favorite: Boolean = false,
    val imageUrl: String? = null,
    val createdAt: String? = null,
    val items: List<OutfitItemResponse> = emptyList(),
)

fun OutfitResponse.toModel(): Outfit = Outfit(
    id = id,
    userId = 0,
    name = name,
    description = description.orEmpty(),
    season = season.joinToString(", "),
    style = style.joinToString(", "),
    favorite = favorite,
    imageUrl = imageUrl,
    createdAt = System.currentTimeMillis(),
    itemIds = items.sortedBy { it.position }.map { it.id },
	syncStatus = SyncStatus.SYNCED,
)
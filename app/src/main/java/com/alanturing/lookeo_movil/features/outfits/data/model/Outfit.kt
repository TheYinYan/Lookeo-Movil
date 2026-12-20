package com.alanturing.lookeo_movil.features.outfits.data.model

import com.alanturing.lookeo_movil.core.data.model.SyncStatus

data class Outfit(
    val id: Int,
    val userId: Int,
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
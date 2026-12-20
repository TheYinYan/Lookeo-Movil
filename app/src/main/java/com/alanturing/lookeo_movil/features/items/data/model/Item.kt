package com.alanturing.lookeo_movil.features.items.data.model

import com.alanturing.lookeo_movil.core.data.model.SyncStatus

data class Item(
    val id: Int,
    val userId: Int,
    val tipo: String,
    val category: String = "",
    val color: String,
    val temporada: String,
    val ocasion: String,
    val notas: String,
    val imageUrl: String? = null,
    val favorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
	val syncStatus: SyncStatus = SyncStatus.SYNCED,
)
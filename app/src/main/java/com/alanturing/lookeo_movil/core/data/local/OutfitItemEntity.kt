package com.alanturing.lookeo_movil.core.data.local

import androidx.room3.Entity

@Entity(
    tableName = "outfit_item",
    primaryKeys = ["outfitId", "itemId"],
)
data class OutfitItemEntity(
    val outfitId: Int,
    val itemId: Int,
    val position: Int,
)
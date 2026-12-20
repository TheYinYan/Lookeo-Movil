package com.alanturing.lookeo_movil.core.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit

@Entity(tableName = "outfit")
data class OutfitEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val userId: Int,
    val name: String,
    val description: String = "",
    val season: String,
    val style: String,
    val favorite: Boolean = false,
    val imageUrl: String?,
    val createdAt: Long,
    val syncStatus: String = SyncStatus.SYNCED.name,
)

fun OutfitEntity.toModel(itemIds: List<Int>): Outfit = Outfit(
    id = id,
    userId = userId,
    name = name,
    description = description,
    season = season,
    style = style,
    favorite = favorite,
    imageUrl = imageUrl,
    createdAt = createdAt,
    itemIds = itemIds,
    syncStatus = SyncStatus.valueOf(syncStatus),
)

fun Outfit.toEntity(): OutfitEntity = OutfitEntity(
    id = id,
    userId = userId,
    name = name,
    description = description,
    season = season,
    style = style,
    favorite = favorite,
    imageUrl = imageUrl,
    createdAt = createdAt,
    syncStatus = syncStatus.name,
)
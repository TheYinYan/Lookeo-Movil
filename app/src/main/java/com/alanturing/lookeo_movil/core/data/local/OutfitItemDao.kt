package com.alanturing.lookeo_movil.core.data.local

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OutfitItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<OutfitItemEntity>)

    @Query("SELECT * FROM outfit_item WHERE outfitId = :outfitId ORDER BY position ASC")
    fun observeByOutfitId(outfitId: Int): Flow<List<OutfitItemEntity>>

    @Query("SELECT * FROM outfit_item WHERE outfitId = :outfitId ORDER BY position ASC")
    suspend fun getByOutfitId(outfitId: Int): List<OutfitItemEntity>

    @Query("DELETE FROM outfit_item WHERE outfitId = :outfitId")
    suspend fun deleteByOutfitId(outfitId: Int)
}
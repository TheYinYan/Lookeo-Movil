package com.alanturing.lookeo_movil.core.data.local

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OutfitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(outfit: OutfitEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(outfits: List<OutfitEntity>)

    @Query("SELECT * FROM outfit WHERE userId = :userId ORDER BY createdAt DESC")
    fun observeByUser(userId: Int): Flow<List<OutfitEntity>>

    @Query("SELECT * FROM outfit WHERE id = :id")
    fun observeById(id: Int): Flow<OutfitEntity?>

    @Query("SELECT * FROM outfit WHERE syncStatus != 'SYNCED'")
    suspend fun getPending(): List<OutfitEntity>

    @Query("DELETE FROM outfit WHERE id = :id")
    suspend fun deleteById(id: Int)

	@Query("SELECT * FROM outfit WHERE userId = :userId")
	suspend fun getByUser(userId: Int): List<OutfitEntity>

	@Query("DELETE FROM outfit WHERE userId = :userId")
	suspend fun clearByUser(userId: Int)

	@Query("SELECT * FROM outfit WHERE userId = :userId AND syncStatus = 'SYNCED'")
	suspend fun getSyncedByUser(userId: Int): List<OutfitEntity>

    @Query("DELETE FROM outfit WHERE userId = :userId AND syncStatus = 'SYNCED'")
    suspend fun clearSyncedByUser(userId: Int)
}
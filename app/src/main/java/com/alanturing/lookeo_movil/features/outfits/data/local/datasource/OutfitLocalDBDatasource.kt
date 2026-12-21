package com.alanturing.lookeo_movil.features.outfits.data.local.datasource

import com.alanturing.lookeo_movil.core.data.local.OutfitDao
import com.alanturing.lookeo_movil.core.data.local.OutfitItemDao
import com.alanturing.lookeo_movil.core.data.local.toEntity
import com.alanturing.lookeo_movil.core.data.local.toModel
import com.alanturing.lookeo_movil.core.data.local.OutfitItemEntity
import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class OutfitLocalDBDatasource @Inject constructor(
    private val outfitDao: OutfitDao,
    private val outfitItemDao: OutfitItemDao,
) : OutfitLocalDataSource {

    override fun observeOutfitsByUser(userId: Int): Flow<List<Outfit>> {
        return outfitDao.observeByUser(userId).map { entities ->
            entities
				.filter { it.syncStatus != SyncStatus.PENDING_DELETE.name }
				.map { entity -> entity.toModel(itemIdsOf(entity.id)) }
        }
    }

    override fun observeOutfitById(id: Int): Flow<Outfit?> {
        return outfitDao.observeById(id).map { entity ->
            if (entity == null || entity.syncStatus == SyncStatus.PENDING_DELETE.name) {
				null
			} else {
				entity.toModel(itemIdsOf(entity.id))
			}
        }
    }

    override suspend fun saveOutfit(outfit: Outfit) {
        outfitDao.upsert(outfit.toEntity())
		replaceOutfitItems(outfit)
    }

    override suspend fun saveOutfits(outfits: List<Outfit>) {
        outfits.forEach { saveOutfit(it) }
    }

    override suspend fun clearOutfitsByUser(userId: Int) {
        val outfits = outfitDao.getByUser(userId)
		outfits.forEach { outfitItemDao.deleteByOutfitId(it.id) }
		outfitDao.clearByUser(userId)
    }

    override suspend fun deleteOutfitById(id: Int) {
		outfitItemDao.deleteByOutfitId(id)
        outfitDao.deleteById(id)
    }

	override suspend fun getPendingOutfits(): List<Outfit> {
		return outfitDao.getPending().map { entity ->
			entity.toModel(itemIdsOf(entity.id))
		}
	}

	override suspend fun clearSyncedOutfitsByUser(userId: Int) {
		val synced = outfitDao.getSyncedByUser(userId)
		synced.forEach { outfitItemDao.deleteByOutfitId(it.id) }
        outfitDao.clearSyncedByUser(userId)
	}

	private suspend fun itemIdsOf(outfitId: Int): List<Int> {
		return outfitItemDao.getByOutfitId(outfitId).map { it.itemId }
	}

	private suspend fun replaceOutfitItems(outfit: Outfit) {
		outfitItemDao.deleteByOutfitId(outfit.id)
		if (outfit.itemIds.isEmpty()) return

		val rows = outfit.itemIds.mapIndexed { index, itemId ->
			OutfitItemEntity(
				outfitId = outfit.id,
				itemId = itemId,
				position = index,
			)
		}
		outfitItemDao.upsertAll(rows)
	}
}

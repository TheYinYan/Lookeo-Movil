package com.alanturing.lookeo_movil.features.outfits.data.repository

import com.alanturing.lookeo_movil.core.data.model.SyncStatus
import com.alanturing.lookeo_movil.features.auth.data.repository.UserRepository
import com.alanturing.lookeo_movil.features.outfits.data.local.datasource.OutfitLocalDataSource
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.features.outfits.data.remote.OutfitRemoteDataSource
import com.alanturing.lookeo_movil.features.outfits.data.remote.model.CreateOutfitBody
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class OutfitRepositoryImpl @Inject constructor(
	private val remoteDataSource: OutfitRemoteDataSource,
	private val localDataSource: OutfitLocalDataSource,
	private val userRepository: UserRepository,
) : OutfitRepository {

	@OptIn(ExperimentalCoroutinesApi::class)
    override fun observeOutfits(): Flow<List<Outfit>> {
        return userRepository.observeUser().flatMapLatest { user ->
            if (user == null) {
                flowOf(emptyList())
            } else {
                localDataSource.observeOutfitsByUser(user.id)
            }
        }
    }

	override fun observeOutfit(id: Int): Flow<Outfit?> {
		return localDataSource.observeOutfitById(id)
	}

	companion object {
		const val DEFAULT_OUTFIT_IMAGE_URL =
			"https://images.unsplash.com/photo-1483985988355-763728e1935b?w=500"
	}

	override suspend fun updateOutfit(outfit: Outfit): Result<Outfit> {
		val token = userRepository.getToken()
		if (token.isNullOrBlank()) {
			return Result.failure(Exception("No hay sesión activa"))
		}

		if (outfit.id < 0) {
			val local = outfit.copy(syncStatus = SyncStatus.PENDING_CREATE)
			localDataSource.saveOutfit(local)
			return Result.success(local)
		}

		val body = buildBody(
			name = outfit.name,
			description = outfit.description,
			season = outfit.season,
			style = outfit.style,
			favorite = outfit.favorite,
			imageUrl = outfit.imageUrl,
			itemIds = outfit.itemIds,
		)
		val result = remoteDataSource.updateOutfit(outfit.id, body)

		return result.fold(
			onSuccess = { updated ->
				val toSave = updated.copy(
					userId = if (updated.userId <= 0) outfit.userId else updated.userId,
					syncStatus = SyncStatus.SYNCED,
					createdAt = outfit.createdAt,
				)
				localDataSource.saveOutfit(toSave)
				Result.success(toSave)
			},
			onFailure = {
				val pending = outfit.copy(syncStatus = SyncStatus.PENDING_UPDATE)
				localDataSource.saveOutfit(pending)
				Result.success(pending)
			},
		)
	}

    override suspend fun createOutfit(
        name: String,
        description: String,
        season: String,
        style: String,
        itemIds: List<Int>,
        favorite: Boolean,
        imageUrl: String?,
    ): Result<Outfit> {
        val token = userRepository.getToken()
        if (token.isNullOrBlank()) {
            return Result.failure(Exception("No hay sesión activa"))
        }

		val user = userRepository.observeUser().filterNotNull().firstOrNull()
			?: return Result.failure(Exception("No hay usuario en sesión"))

		val body = buildBody(name, description, season, style, favorite, imageUrl, itemIds)
		val result = remoteDataSource.createOutfit(body)

		return result.fold(
			onSuccess = { created ->
				val toSave = created.copy(
					userId = if (created.userId <= 0) user.id else created.userId,
					syncStatus = SyncStatus.SYNCED,
				)
				localDataSource.saveOutfit(toSave)
				Result.success(toSave)
			},
			onFailure = {
				val local = Outfit(
					id = nextLocalId(),
					userId = user.id,
					name = name,
					description = description,
					season = season,
					style = style,
					imageUrl = imageUrl ?: DEFAULT_OUTFIT_IMAGE_URL,
					favorite = favorite,
					itemIds = itemIds,
					syncStatus = SyncStatus.PENDING_CREATE,
				)
				localDataSource.saveOutfit(local)
				Result.success(local)
			}
		)
	}

	override suspend fun deleteOutfit(id: Int): Result<Unit> {
		val token = userRepository.getToken()
		if (token.isNullOrBlank()) {
			return Result.failure(Exception("No hay sesión activa"))
		}

		val local = localDataSource.observeOutfitById(id).firstOrNull()
			?: return Result.failure(Exception("Outfit no encontrado"))

		if (local.id < 0 || local.syncStatus == SyncStatus.PENDING_CREATE) {
			localDataSource.deleteOutfitById(local.id)
			return Result.success(Unit)
		}

		localDataSource.saveOutfit(local.copy(syncStatus = SyncStatus.PENDING_DELETE))

		return remoteDataSource.deleteOutfit(local.id).fold(
			onSuccess = {
				localDataSource.deleteOutfitById(local.id)
				Result.success(Unit)
			},
			onFailure = {
				Result.success(Unit)
			},
		)
	}

    override suspend fun refresh(): Result<Unit> {
        val user = userRepository.observeUser().filterNotNull().firstOrNull()
            ?: return Result.failure(Exception("No hay usuario en sesión"))

        val result = remoteDataSource.getMyOutfits()
        return result.map { outfits ->
            val outfitsWithUser = outfits.map { outfit ->
                if (outfit.userId <= 0) outfit.copy(userId = user.id) else outfit
            }
            localDataSource.clearSyncedOutfitsByUser(user.id)
            localDataSource.saveOutfits(outfitsWithUser)
        }
    }

	override suspend fun syncPending(): Result<Unit> {
		val pending = localDataSource.getPendingOutfits()

		for ((id, userId, name, description, season, style, favorite, imageUrl, createdAt, itemIds, syncStatus) in pending) {
			when (syncStatus) {
				SyncStatus.PENDING_CREATE -> {
					val body = buildBody(
						name = name,
						description = description,
						season = season,
						style = style,
						favorite = favorite,
						imageUrl = imageUrl,
						itemIds = itemIds,
					)
					remoteDataSource.createOutfit(body).onSuccess { created ->
						localDataSource.deleteOutfitById(id)
						localDataSource.saveOutfit(
							created.copy(
								userId = if (created.userId <= 0) userId else created.userId,
								syncStatus = SyncStatus.SYNCED,
							)
						)
					}
				}

				SyncStatus.PENDING_UPDATE -> {
					val body = buildBody(
						name = name,
						description = description,
						season = season,
						style = style,
						favorite = favorite,
						imageUrl = imageUrl,
						itemIds = itemIds,
					)
					remoteDataSource.updateOutfit(id, body).onSuccess { updated ->
						localDataSource.saveOutfit(
							updated.copy(
								userId = if (updated.userId <= 0) userId else updated.userId,
								syncStatus = SyncStatus.SYNCED,
								createdAt = createdAt,
							)
						)
					}
				}
				SyncStatus.SYNCED -> Unit
				SyncStatus.PENDING_DELETE -> {
					remoteDataSource.deleteOutfit(id).onSuccess {
						localDataSource.deleteOutfitById(id)
					}
				}
			}
		}
		return Result.success(Unit)
	}

	private fun buildBody(
		name: String,
		description: String = "",
		season: String,
		style: String,
		favorite: Boolean = false,
		imageUrl: String?,
		itemIds: List<Int>,
	): CreateOutfitBody {
		return CreateOutfitBody(
			name = name,
			description = description.ifBlank { null },
			season = listOf(season),
			style = listOf(style),
			favorite = favorite,
			imageUrl = if (imageUrl.isNullOrBlank()) DEFAULT_OUTFIT_IMAGE_URL else imageUrl,
			itemIds = itemIds.filter { it > 0 },
		)
	}

	private suspend fun nextLocalId(): Int {
		val pendingCreates = localDataSource.getPendingOutfits()
			.filter { it.syncStatus == SyncStatus.PENDING_CREATE }
		val minId = pendingCreates.minOfOrNull { it.id } ?: 0
		return if (minId < 0) minId - 1 else -1
	}
}
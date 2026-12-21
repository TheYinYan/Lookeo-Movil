package com.alanturing.lookeo_movil.features.outfits.data.repository

import com.alanturing.lookeo_movil.features.auth.data.repository.UserRepository
import com.alanturing.lookeo_movil.features.outfits.data.remote.OutfitRemoteDataSource
import javax.inject.Inject

class OutfitRepositoryImpl @Inject constructor(
    private val remoteDataSource: OutfitRemoteDataSource,
    private val localDataSource: OutfitRemoteDataSource,
    private val userRepository: UserRepository,
) : OutfitRepository {


}
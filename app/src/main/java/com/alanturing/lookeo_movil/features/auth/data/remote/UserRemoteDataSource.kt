package com.alanturing.lookeo_movil.features.auth.data.remote

import com.alanturing.lookeo_movil.features.auth.data.model.User
import com.alanturing.lookeo_movil.features.auth.data.remote.model.UserSession

interface UserRemoteDataSource {

    suspend fun login(email: String, password: String): Result<UserSession>
    suspend fun register(email: String, name: String, password: String): Result<UserSession>
    suspend fun getUserById(id: Int): Result<User>
    suspend fun updateUser(id: Int, name: String, email: String, imageUrl: String?): Result<User>
}

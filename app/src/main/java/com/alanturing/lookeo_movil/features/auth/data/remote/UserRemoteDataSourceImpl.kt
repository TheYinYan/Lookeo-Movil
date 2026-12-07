package com.alanturing.lookeo_movil.features.auth.data.remote

import com.alanturing.lookeo_movil.features.auth.data.model.User
import com.alanturing.lookeo_movil.core.data.remote.LookeoApi
import com.alanturing.lookeo_movil.features.auth.data.remote.model.LoginBody
import com.alanturing.lookeo_movil.features.auth.data.remote.model.RegisterBody
import com.alanturing.lookeo_movil.features.auth.data.remote.model.UserSession
import com.alanturing.lookeo_movil.features.auth.data.remote.dto.UserResponse
import com.alanturing.lookeo_movil.features.auth.data.remote.model.UpdateUserBody
import retrofit2.HttpException
import java.util.Date
import java.time.Instant
import javax.inject.Inject

class UserRemoteDataSourceImpl
    @Inject constructor(
    private val api: LookeoApi
) : UserRemoteDataSource {


    override suspend fun register(email: String, name: String, password: String): Result<UserSession> {
        val body = RegisterBody(email, name, password)
        return runCatching {
            val response = api.register(body)

            UserSession(
                user = response.user.toModel(),
                token = response.token
            )
        }
    }

    override suspend fun login(email: String, password: String): Result<UserSession> {
        val body = LoginBody(email, password)

        return try {
            val response = api.login(body)

            Result.success(
                UserSession(
                    user = response.user.toModel(),
                    token = response.token
                )
            )
        } catch (error: HttpException) {
            Result.failure(
                Exception("Error al iniciar sesión", error)
            )
        } catch (error: Exception) {
            Result.failure(error)
        }
    }

    override suspend fun getUserById(id: Int): Result<User> {
        return try {
            val response = api.getUserById(id)
            val userResponse = response.body()
            if (response.isSuccessful && userResponse != null) {
                Result.success(userResponse.toModel())
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (error: Exception) {
            Result.failure(error)
        }
    }

    override suspend fun updateUser(id: Int, name: String, email: String, imageUrl: String?): Result<User> {
        return try {
            val body = UpdateUserBody(name, email, imageUrl)
            val response = api.updateUser(id, body)
            val userResponse = response.body()
            if (response.isSuccessful && userResponse != null) {
                Result.success(userResponse.toModel())
            } else {
                val errorDetail = response.errorBody()?.string() ?: "Sin detalle"
                Result.failure(Exception("Error ${response.code()}: $errorDetail"))
            }
        } catch (error: Exception) {
            Result.failure(error)
        }
    }
}

fun UserResponse.toModel(): User {
    return User(
        id = this.id,
        name = this.name,
        email = this.email,
        createdAt = Date.from(Instant.parse(this.createdAt)),
        imageUrl = this.imageUrl
    )
}

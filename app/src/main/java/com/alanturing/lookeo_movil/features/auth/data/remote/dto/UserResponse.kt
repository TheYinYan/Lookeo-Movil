package com.alanturing.lookeo_movil.features.auth.data.remote.dto

data class UserResponse(
    val id: Int,
    val name: String,
    val email: String,
    val imageUrl: String?,
    val createdAt: String
)
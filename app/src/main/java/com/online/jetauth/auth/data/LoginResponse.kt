package com.online.jetauth.auth.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    @SerialName("id")
    val id: String,                // Mongo ObjectId is String

    @SerialName("username")
    val username: String,

    @SerialName("email")
    val email: String,

    @SerialName("accessToken")
    val accessToken: String,

    @SerialName("refreshToken")
    val refreshToken: String
)

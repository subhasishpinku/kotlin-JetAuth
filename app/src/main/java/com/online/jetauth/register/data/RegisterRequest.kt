package com.online.jetauth.register.data

// auth/data/RegisterRequest.kt

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
)

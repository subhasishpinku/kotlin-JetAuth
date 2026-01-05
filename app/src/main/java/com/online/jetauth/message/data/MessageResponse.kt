package com.online.jetauth.message.data

import kotlinx.serialization.Serializable

@Serializable
data class MessageResponse(
    val message: String,
)
package com.online.jetauth.auth.data

import com.online.jetauth.data.network.NetworkResult
import com.online.jetauth.forgotpass.data.ForgotPasswordRequest
import com.online.jetauth.message.data.MessageResponse
import com.online.jetauth.register.data.RegisterRequest

interface LoginRepository {

    suspend fun login(
        username: String,
        password: String,
    ): NetworkResult<LoginResponse>

    suspend fun user(): NetworkResult<LoginResponse>

    suspend fun register(
        request: RegisterRequest,
    ): NetworkResult<MessageResponse>

    suspend fun forgotPassword(
        request: ForgotPasswordRequest,
    ): NetworkResult<MessageResponse>
}

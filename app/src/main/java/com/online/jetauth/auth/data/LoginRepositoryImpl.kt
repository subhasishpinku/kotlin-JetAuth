package com.online.jetauth.auth.data

import com.online.jetauth.data.network.NetworkResult
import com.online.jetauth.data.network.http.NetworkClient
import com.online.jetauth.forgotpass.data.ForgotPasswordRequest
import com.online.jetauth.message.data.MessageResponse
import com.online.jetauth.register.data.RegisterRequest
import kotlinx.serialization.Serializable
import javax.inject.Inject

private const val URL_LOGIN = "/auth/login"
private const val URL_USER = "/auth/me"
private const val URL_REGISTER = "/auth/register"
private const val URL_FORGOT_PASSWORD = "/auth/forgot-password"
class LoginRepositoryImpl @Inject constructor(
    private val networkClient: NetworkClient,
) : LoginRepository {

    override suspend fun login(
        username: String,
        password: String,
    ): NetworkResult<LoginResponse> = networkClient.post<LoginRequest, LoginResponse>(
        url = URL_LOGIN,
        body = LoginRequest(username, password),
        responseSerializer = LoginResponse.serializer(),
    )

    override suspend fun user(): NetworkResult<LoginResponse> = networkClient.get<LoginResponse>(
        url = URL_USER,
        responseSerializer = LoginResponse.serializer(),
    )

    override suspend fun register(
        request: RegisterRequest,
    ): NetworkResult<MessageResponse> =
        networkClient.post(
            url = URL_REGISTER,
            body = request,
            responseSerializer = MessageResponse.serializer(),
        )

    override suspend fun forgotPassword(
        request: ForgotPasswordRequest,
    ): NetworkResult<MessageResponse> =
        networkClient.post(
            url = URL_FORGOT_PASSWORD,
            body = request,
            responseSerializer = MessageResponse.serializer(),
        )
}



@Serializable
data class LoginRequest(
    val username: String,
    val password: String,
)


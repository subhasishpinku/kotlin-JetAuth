package com.online.jetauth.auth.data

import com.online.jetauth.auth.data.LoginRepository
import com.online.jetauth.auth.data.LoginResponse
import com.online.jetauth.data.network.NetworkResult
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    suspend operator fun invoke(): NetworkResult<LoginResponse> = repository.user()
}

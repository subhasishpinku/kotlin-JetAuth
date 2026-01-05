package com.online.jetauth.register.data

import com.online.jetauth.auth.data.LoginRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: LoginRepository,
) {
    suspend operator fun invoke(
        username: String,
        email: String,
        password: String,
    ) = repository.register(
        RegisterRequest(username, email, password),
    )
}

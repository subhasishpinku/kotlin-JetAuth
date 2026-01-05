package com.online.jetauth.forgotpass.data

import com.online.jetauth.auth.data.LoginRepository
import javax.inject.Inject

class ForgotPasswordUseCase @Inject constructor(
    private val repository: LoginRepository,
) {
    suspend operator fun invoke(email: String) =
        repository.forgotPassword(ForgotPasswordRequest(email))
}

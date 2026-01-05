package com.online.jetauth.commons


sealed class RegisterEvent : ViewEvent {
    data class Submit(
        val username: String,
        val email: String,
        val password: String,
    ) : RegisterEvent()
}


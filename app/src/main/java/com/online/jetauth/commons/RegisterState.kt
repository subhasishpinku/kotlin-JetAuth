package com.online.jetauth.commons

data class RegisterState(
    val isLoading: Boolean = false,
    val error: String? = null,
) : ViewState
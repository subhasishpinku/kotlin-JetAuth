package com.online.jetauth.commons


sealed class RegisterNavigationEvent {
    object Success : RegisterNavigationEvent()
}

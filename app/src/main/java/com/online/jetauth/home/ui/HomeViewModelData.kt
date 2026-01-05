package com.online.jetauth.home.ui

import com.online.jetauth.commons.ViewEvent
import com.online.jetauth.commons.ViewState

sealed class HomeEvent : ViewEvent {
    object ShowLogoutDialog : HomeEvent()
    object ConfirmLogout : HomeEvent()
    object DismissLogoutDialog : HomeEvent()
}

data class HomeState(
    val showLogoutDialog: Boolean = false,
) : ViewState

sealed class HomeNavigationEvents {
    data object LoggedOut : HomeNavigationEvents()
}
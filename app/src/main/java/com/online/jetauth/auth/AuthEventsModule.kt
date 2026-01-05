package com.online.jetauth.auth

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import com.online.jetauth.auth.ui.LoginNavigationEvents
import com.online.jetauth.commons.ViewModelEvents
import com.online.jetauth.commons.ViewModelEventsImpl

@InstallIn(ViewModelComponent::class)
@Module
abstract class AuthEventsModule {
    @Binds
    abstract fun bindLoginViewModelEvents(
        impl: ViewModelEventsImpl<LoginNavigationEvents>,
    ): ViewModelEvents<LoginNavigationEvents>
}
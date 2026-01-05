package com.online.jetauth.home

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import com.online.jetauth.commons.ViewModelEvents
import com.online.jetauth.commons.ViewModelEventsImpl
import com.online.jetauth.home.ui.HomeNavigationEvents

@InstallIn(ViewModelComponent::class)
@Module
abstract class HomeEventsModule {
    @Binds
    abstract fun bindHomeViewModelEvents(
        impl: ViewModelEventsImpl<HomeNavigationEvents>,
    ): ViewModelEvents<HomeNavigationEvents>
}
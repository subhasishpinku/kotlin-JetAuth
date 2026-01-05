package com.online.jetauth.commons


import com.online.jetauth.commons.RegisterNavigationEvent
import com.online.jetauth.commons.ViewModelEvents
import com.online.jetauth.commons.ViewModelEventsImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
abstract class ViewModelEventsModule {

    @Binds
    @ViewModelScoped
    abstract fun bindRegisterNavigationEvents(
        impl: ViewModelEventsImpl<RegisterNavigationEvent>
    ): ViewModelEvents<RegisterNavigationEvent>
}

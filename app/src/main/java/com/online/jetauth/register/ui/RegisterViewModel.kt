package com.online.jetauth.register.ui


import androidx.lifecycle.viewModelScope
import com.online.jetauth.commons.EventStateViewModel
import com.online.jetauth.commons.RegisterEvent
import com.online.jetauth.commons.RegisterNavigationEvent
import com.online.jetauth.commons.RegisterState
import com.online.jetauth.commons.ViewModelEvents
import com.online.jetauth.data.network.NetworkResult
import com.online.jetauth.register.data.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    viewModelEvents: ViewModelEvents<RegisterNavigationEvent>,
) : EventStateViewModel<RegisterState, RegisterEvent>(),
    ViewModelEvents<RegisterNavigationEvent> by viewModelEvents {

    override val _state = MutableStateFlow(RegisterState())

    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.Submit -> register(event)
        }
    }

    private fun register(event: RegisterEvent.Submit) = viewModelScope.launch {
        updateState(_state.value.copy(isLoading = true, error = null))

        when (
            val result = registerUseCase(
                event.username,
                event.email,
                event.password
            )
        ) {
            is NetworkResult.Success -> {
                sendEvent(RegisterNavigationEvent.Success)
            }

            is NetworkResult.Error -> {
                updateState(
                    _state.value.copy(
                        error = "Registration failed"
                    )
                )
            }
        }

        updateState(_state.value.copy(isLoading = false))
    }
}

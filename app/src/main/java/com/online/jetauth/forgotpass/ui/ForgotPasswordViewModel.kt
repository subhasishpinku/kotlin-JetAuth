package com.online.jetauth.forgotpass.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.online.jetauth.data.network.NetworkResult
import com.online.jetauth.forgotpass.data.ForgotPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    private val forgotPasswordUseCase: ForgotPasswordUseCase,
) : ViewModel() {

    val message = MutableStateFlow<String?>(null)

    fun submit(email: String) = viewModelScope.launch {
        when (val result = forgotPasswordUseCase(email)) {
            is NetworkResult.Success -> message.value = result.data.message
            is NetworkResult.Error -> message.value = "Failed to send reset link"
        }
    }
}

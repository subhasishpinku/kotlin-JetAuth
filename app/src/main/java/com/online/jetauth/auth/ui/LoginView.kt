package com.online.jetauth.auth.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.online.jetauth.R
import com.online.jetauth.commons.ViewEvent
import com.online.jetauth.ui.theme.JetAuthPreview
import com.online.jetauth.ui.theme.JetAuthTheme

@Composable
fun LoginView(
    viewModel: LoginViewModel = hiltViewModel(),
    onLoginSuccess: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    Login(
        state = state.value,
        onEvent = { viewModel.onEvent(it) },
        onRegisterClick = onRegisterClick,
        onForgotPasswordClick = onForgotPasswordClick,
    )

    ViewEvent(viewModel.eventsFlow) { event ->
        when (event) {
            LoginNavigationEvents.Authenticated -> onLoginSuccess()
        }
    }
}

@Composable
private fun Login(
    state: LoginState = LoginState(),
    onEvent: (LoginEvent) -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            Image(
                modifier = Modifier.size(100.dp),
                painter = painterResource(R.mipmap.ic_launcher_round),
                contentDescription = null,
            )

            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
            )

            Text(
                text = "Login to continue",
                style = MaterialTheme.typography.bodyMedium,
            )

            // Username
            OutlinedTextField(
                value = state.username,
                onValueChange = { onEvent(LoginEvent.UserNameChanged(it)) },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                isError = state.usernameError != null,
                singleLine = true,
            )

            AnimatedVisibility(state.usernameError != null) {
                Text(
                    text = state.usernameError.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
            }

            // Password
            OutlinedTextField(
                value = state.password,
                onValueChange = { onEvent(LoginEvent.PasswordChanged(it)) },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation =
                if (state.isPasswordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { onEvent(LoginEvent.TogglePasswordVisibility) }) {
                        Icon(
                            painter = painterResource(
                                if (state.isPasswordVisible)
                                    R.drawable.ic_eye_open
                                else
                                    R.drawable.ic_eye_closed
                            ),
                            contentDescription = null,
                        )
                    }
                },
                isError = state.passwordError != null,
            )

            AnimatedVisibility(state.passwordError != null) {
                Text(
                    text = state.passwordError.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
            }

            AnimatedVisibility(state.loginError != null) {
                Text(
                    text = state.loginError.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                )
            }

            Button(
                onClick = { onEvent(LoginEvent.LoginClicked) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isLoading,
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                } else {
                    Text("Login")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                TextButton(onClick = onForgotPasswordClick) {
                    Text("Forgot Password?", fontSize = 12.sp)
                }
                TextButton(onClick = onRegisterClick) {
                    Text("Sign Up", fontSize = 12.sp)
                }
            }
        }
    }
}

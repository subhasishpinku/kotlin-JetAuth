package com.online.jetauth.forgotpass.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable
fun ForgotPasswordView(
    viewModel: ForgotPasswordViewModel = hiltViewModel(),
) {
    val message by viewModel.message.collectAsStateWithLifecycle(initialValue = null)

    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { viewModel.submit(email) }) {
            Text("Send Reset Link")
        }

//        message?.let {
//            Spacer(Modifier.height(12.dp))
//            Text(it)
//        }
    }
}

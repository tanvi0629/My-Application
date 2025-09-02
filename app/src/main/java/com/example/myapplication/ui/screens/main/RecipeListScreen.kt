@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myapplication.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.AuthViewModel
import androidx.compose.material3.CenterAlignedTopAppBar


@Composable
fun ProfileScreen(
    authViewModel: AuthViewModel,
    onLogout: () -> Unit
) {
    val loginSuccess = authViewModel.loginSuccess.collectAsState()
    val loginError = authViewModel.loginError.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Profile") }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when {
                loginSuccess.value -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("✅ Logged in successfully!")
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(onClick = {
                            authViewModel.resetLoginSuccess() // reset state
                            onLogout()
                        }) {
                            Text("Logout")
                        }
                    }
                }

                loginError.value != null -> {
                    Text("⚠ Error: ${loginError.value}")
                }

                else -> {
                    Text("No active session.")
                }
            }
        }
    }
}

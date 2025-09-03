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
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun ProfileScreen(
    authViewModel: AuthViewModel= viewModel(),
    onLogout: () -> Unit
) {
    val loginSuccess = authViewModel.uiState.collectAsState()
    val loginError = authViewModel.uiState.collectAsState()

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
//                loginSuccess.value -> {
//                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                        Text("✅ Logged in successfully!")
//                        Spacer(modifier = Modifier.height(20.dp))
//                        Button(onClick = { // reset state
//                            onLogout()
//                        }) {
//                            Text("Logout")
//                        }
//                    }
//                }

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

package com.example.myapplication.ui.screens.auth



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(
    authViewModel: AuthViewModel,
    onNavigateBack: () -> Unit
) {
    val authState by authViewModel.authState.collectAsState(initial = null)
    var email by remember { mutableStateOf("") }

    // Clear password reset state when leaving screen
    DisposableEffect(Unit) {
        onDispose {
            authViewModel.uiState.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Top App Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = "Forgot Password",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon
            Image(
                painter = painterResource(id = R.drawable.ic_food),
                contentDescription = "Reset Password",
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Reset Password",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Enter your email address and we'll send you a link to reset your password.",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Email TextField
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                leadingIcon = {
                    Icon(Icons.Default.Email, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

//            // Send Reset Link Button
//            Button(
//                onClick = { authViewModel.uiState.resetPassword(email) },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(50.dp),
//                enabled = !authState.isLoading && email.isNotBlank()
//            ) {
//                if (authState.isLoading) {
//                    CircularProgressIndicator(
//                        size = 20.dp,
//                        color = MaterialTheme.colorScheme.onPrimary
//                    )
//                } else {
//                    Text("Send Reset Link", fontSize = 16.sp)
//                }
//            }
//
//            // Success Message
//            if (authState.isPasswordResetSent) {
//                Spacer(modifier = Modifier.height(16.dp))
//                Card(
//                    colors = CardDefaults.cardColors(
//                        containerColor = MaterialTheme.colorScheme.primaryContainer
//                    ),
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Column(
//                        modifier = Modifier.padding(16.dp),
//                        horizontalAlignment = Alignment.CenterHorizontally
//                    ) {
//                        Text(
//                            text = "✓ Reset Link Sent!",
//                            color = MaterialTheme.colorScheme.onPrimaryContainer,
//                            fontWeight = FontWeight.Medium,
//                            fontSize = 16.sp
//                        )
//                        Spacer(modifier = Modifier.height(8.dp))
//                        Text(
//                            text = "Check your email for password reset instructions.",
//                            color = MaterialTheme.colorScheme.onPrimaryContainer,
//                            textAlign = TextAlign.Center
//                        )
//                    }
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//
//                TextButton(
//                    onClick = onNavigateBack,
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text("Back to Login")
//                }
//            }
//
//            // Error Message
//            authState.error?.let { error ->
//                Spacer(modifier = Modifier.height(16.dp))
//                Card(
//                    colors = CardDefaults.cardColors(
//                        containerColor = MaterialTheme.colorScheme.errorContainer
//                    ),
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text(
//                        text = error,
//                        modifier = Modifier.padding(16.dp),
//                        color = MaterialTheme.colorScheme.onErrorContainer,
//                        textAlign = TextAlign.Center
//                    )
//                }
//            }
        }
    }
}
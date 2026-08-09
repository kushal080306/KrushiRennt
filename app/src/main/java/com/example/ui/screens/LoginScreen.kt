package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val userState by viewModel.userState.collectAsState()
    val language by viewModel.languageFlow.collectAsState(initial = "en")

    if (userState != null) {
        onLoginSuccess()
    }

    val title = if (language == "kn") "ಕೃಷಿRent ಗೆ ಸುಸ್ವಾಗತ" else "Welcome to KrushiRent"
    val subtitle = if (language == "kn") "ನಿಮ್ಮ ಉಪಕರಣವನ್ನು ಹುಡುಕಿ" else "Agricultural Equipment Rental Platform"
    val loginText = if (language == "kn") "Google ಮೂಲಕ ಲಾಗಿನ್ ಮಾಡಿ" else "Sign in with Google"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.krushirent_icon_1786257445843),
            contentDescription = "App Logo",
            modifier = Modifier.size(120.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        if (isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { 
                    viewModel.signInWithGoogle(context)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(loginText)
            }
        }
        
        error?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            TextButton(onClick = { viewModel.setLanguage("en") }) {
                Text(text = "English", fontWeight = if (language == "en") FontWeight.Bold else FontWeight.Normal)
            }
            TextButton(onClick = { viewModel.setLanguage("kn") }) {
                Text(text = "ಕನ್ನಡ", fontWeight = if (language == "kn") FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}

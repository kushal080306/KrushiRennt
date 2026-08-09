package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viewmodel.AuthViewModel

@Composable
fun ProfileScreen(viewModel: AuthViewModel, language: String) {
    val user by viewModel.userState.collectAsState()
    
    val title = if (language == "kn") "ಪ್ರೊಫೈಲ್" else "Profile"
    val logoutText = if (language == "kn") "ಲಾಗ್ ಔಟ್" else "Logout"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        
        Text("Name: ${user?.name ?: "User"}", style = MaterialTheme.typography.bodyLarge)
        Text("Email: ${user?.email ?: ""}", style = MaterialTheme.typography.bodyLarge)
        Text("Role: ${user?.role ?: ""}", style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = { viewModel.setLanguage("en") }, enabled = language != "en") {
                Text("English")
            }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = { viewModel.setLanguage("kn") }, enabled = language != "kn") {
                Text("ಕನ್ನಡ")
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { viewModel.signOut() },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text(logoutText)
        }
    }
}

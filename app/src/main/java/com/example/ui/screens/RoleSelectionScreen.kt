package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viewmodel.AuthViewModel

@Composable
fun RoleSelectionScreen(
    viewModel: AuthViewModel,
    onRoleSelected: (String) -> Unit
) {
    val language by viewModel.languageFlow.collectAsState(initial = "en")
    
    val title = if (language == "kn") "ನೀವು ಯಾರು?" else "Who are you?"
    val renterText = if (language == "kn") "ನಾನು ರೈತ (ಉಪಕರಣ ಬೇಕು)" else "I am a Farmer (Need Equipment)"
    val ownerText = if (language == "kn") "ನಾನು ಮಾಲೀಕ (ಉಪಕರಣ ನೀಡುತ್ತೇನೆ)" else "I am an Owner (Have Equipment)"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { 
                viewModel.setRole("RENTER")
                onRoleSelected("RENTER")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text(text = renterText, style = MaterialTheme.typography.titleMedium)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { 
                viewModel.setRole("OWNER")
                onRoleSelected("OWNER")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text(text = ownerText, style = MaterialTheme.typography.titleMedium)
        }
    }
}

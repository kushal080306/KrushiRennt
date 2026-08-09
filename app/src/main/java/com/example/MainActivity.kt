package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MainScreen
import com.example.ui.screens.RoleSelectionScreen
import com.example.ui.theme.MyApplicationTheme
import com.google.firebase.FirebaseApp
import com.example.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val authViewModel: AuthViewModel = viewModel()
                    KrushiRentApp(authViewModel)
                }
            }
        }
    }
}

@Composable
fun KrushiRentApp(viewModel: AuthViewModel) {
    val user by viewModel.userState.collectAsState()
    val role by viewModel.roleFlow.collectAsState(initial = null)

    if (user == null) {
        LoginScreen(viewModel = viewModel, onLoginSuccess = {})
    } else if (role.isNullOrEmpty() && user?.role.isNullOrEmpty()) {
        RoleSelectionScreen(viewModel = viewModel, onRoleSelected = {})
    } else {
        MainScreen(viewModel = viewModel)
    }
}

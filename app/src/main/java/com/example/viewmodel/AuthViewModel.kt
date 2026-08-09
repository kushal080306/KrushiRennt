package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PreferencesManager
import com.example.data.User
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.security.MessageDigest
import java.util.UUID

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private var auth: FirebaseAuth? = null
    private var firestore: FirebaseFirestore? = null
    private val prefs = PreferencesManager(application)
    
    private val _userState = MutableStateFlow<User?>(null)
    val userState: StateFlow<User?> = _userState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    val languageFlow = prefs.languageFlow
    val roleFlow = prefs.roleFlow
    
    init {
        try {
            auth = FirebaseAuth.getInstance()
            firestore = FirebaseFirestore.getInstance()
            checkCurrentUser()
        } catch (e: Exception) {
            Log.e("AuthViewModel", "Firebase not initialized: ${e.message}")
        }
    }
    
    private fun checkCurrentUser() {
        auth?.currentUser?.let { firebaseUser ->
            viewModelScope.launch {
                try {
                    val doc = firestore?.collection("users")?.document(firebaseUser.uid)?.get()?.await()
                    if (doc != null && doc.exists()) {
                        _userState.value = doc.toObject(User::class.java)
                    }
                } catch (e: Exception) {
                    Log.e("AuthViewModel", "Error fetching user", e)
                }
            }
        }
    }
    
    fun setLanguage(lang: String) {
        viewModelScope.launch {
            prefs.setLanguage(lang)
            _userState.value?.let {
                firestore?.collection("users")?.document(it.id)?.update("language", lang)
            }
        }
    }
    
    fun setRole(role: String) {
        viewModelScope.launch {
            prefs.setRole(role)
            _userState.value?.let {
                firestore?.collection("users")?.document(it.id)?.update("role", role)
                _userState.value = it.copy(role = role)
            }
        }
    }

    fun signInWithGoogle(context: Context) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                if (auth == null || firestore == null) {
                    throw IllegalStateException("Firebase is not initialized.")
                }
                
                val credentialManager = CredentialManager.create(context)
                
                // Generate a random nonce
                val rawNonce = UUID.randomUUID().toString()
                val bytes = rawNonce.toByteArray()
                val md = MessageDigest.getInstance("SHA-256")
                val digest = md.digest(bytes)
                val hashedNonce = digest.fold("") { str, it -> str + "%02x".format(it) }

                val webClientId = "YOUR_WEB_CLIENT_ID" // Ideally from BuildConfig

                val googleIdOption = GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(webClientId)
                    .setNonce(hashedNonce)
                    .build()

                val request = GetCredentialRequest.Builder()
                    .addCredentialOption(googleIdOption)
                    .build()

                val result = credentialManager.getCredential(context, request)
                val credential = result.credential

                if (credential is GoogleIdTokenCredential) {
                    val idToken = credential.idToken
                    val authCredential = GoogleAuthProvider.getCredential(idToken, null)
                    val authResult = auth!!.signInWithCredential(authCredential).await()
                    
                    authResult.user?.let { firebaseUser ->
                        val userDoc = firestore!!.collection("users").document(firebaseUser.uid)
                        val docSnapshot = userDoc.get().await()
                        
                        if (!docSnapshot.exists()) {
                            val newUser = User(
                                id = firebaseUser.uid,
                                name = firebaseUser.displayName ?: "",
                                email = firebaseUser.email ?: "",
                            )
                            userDoc.set(newUser).await()
                            _userState.value = newUser
                        } else {
                            _userState.value = docSnapshot.toObject(User::class.java)
                            _userState.value?.role?.let {
                                if (it.isNotEmpty()) {
                                    prefs.setRole(it)
                                }
                            }
                        }
                    }
                } else {
                    _error.value = "Unrecognized credential type."
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Sign-in error", e)
                _error.value = "Sign-in error. Using dummy login for prototype."
                dummyLogin()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun dummyLogin() {
        viewModelScope.launch {
            val dummyId = "dummy_user_123"
            val dummyUser = User(
                id = dummyId,
                name = "Test Farmer",
                email = "test@farmer.com",
                location = "Shivamogga"
            )
            try {
                firestore?.collection("users")?.document(dummyId)?.set(dummyUser)
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Firestore not available for dummy user: ${e.message}")
            }
            _userState.value = dummyUser
        }
    }
    
    fun signOut() {
        try {
            auth?.signOut()
        } catch (e: Exception) {
            Log.e("AuthViewModel", "Error signing out: ${e.message}")
        }
        _userState.value = null
        viewModelScope.launch {
            prefs.clearRole()
        }
    }
}

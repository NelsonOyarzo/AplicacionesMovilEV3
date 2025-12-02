package com.example.tcgtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.tcgtracker.data.dto.LoginRequest
import com.example.tcgtracker.data.dto.RegisterRequest
import com.example.tcgtracker.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Estado para la UI de autenticación
data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false // Se vuelve true tras un registro/login exitoso
)

// Estado para los campos del formulario
data class AuthFormState(
    val username: String = "",
    val email: String = "",
    val password: String = ""
)

class AuthViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _authUiState = MutableStateFlow(AuthUiState())
    val authUiState: StateFlow<AuthUiState> = _authUiState.asStateFlow()

    private val _formState = MutableStateFlow(AuthFormState())
    val formState: StateFlow<AuthFormState> = _formState.asStateFlow()

    // --- Funciones para actualizar los campos del formulario ---
    fun onUsernameChange(username: String) {
        _formState.update { it.copy(username = username) }
    }

    fun onEmailChange(email: String) {
        _formState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _formState.update { it.copy(password = password) }
    }

    // --- Funciones de acción ---
    fun register() {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true)
            val currentState = _formState.value
            val request = RegisterRequest(
                username = currentState.username,
                email = currentState.email,
                password = currentState.password
            )

            authRepository.register(request)
                .onSuccess {
                    _authUiState.value = AuthUiState(isSuccess = true)
                }
                .onFailure { error ->
                    _authUiState.value = AuthUiState(error = error.message)
                }
        }
    }

    fun login() {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true)
            val currentState = _formState.value
            val request = LoginRequest(
                email = currentState.email,
                password = currentState.password
            )

            authRepository.login(request)
                .onSuccess {
                    _authUiState.value = AuthUiState(isSuccess = true)
                }
                .onFailure { error ->
                    _authUiState.value = AuthUiState(error = error.message)
                }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            // Aquí podrías navegar a la pantalla de login o actualizar el estado.
        }
    }
}

// Factory para inyectar el AuthRepository
class AuthViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

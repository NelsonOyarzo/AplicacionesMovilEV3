package com.example.tcgtracker.repository

import android.content.Context
import com.example.tcgtracker.data.ApiClient
import com.example.tcgtracker.data.dto.LoginRequest
import com.example.tcgtracker.data.dto.RegisterRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repositorio para manejar la lógica de registro e inicio de sesión.
 * Utiliza SharedPreferences para guardar el token de autenticación.
 */
class AuthRepository(context: Context) {

    private val authApiService = ApiClient.authApiService

    // Usa SharedPreferences para guardar el token. En una app real,
    // considera usar EncryptedSharedPreferences para mayor seguridad.
    private val sharedPreferences = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    private val authTokenKey = "auth_token"

    suspend fun register(registerRequest: RegisterRequest): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val authResponse = authApiService.register(registerRequest)
                saveAuthToken(authResponse.token)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun login(loginRequest: LoginRequest): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val authResponse = authApiService.login(loginRequest)
                saveAuthToken(authResponse.token)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun logout() {
        withContext(Dispatchers.IO) {
            clearAuthToken()
        }
    }

    private fun saveAuthToken(token: String) {
        sharedPreferences.edit().putString(authTokenKey, token).apply()
    }

    fun getAuthToken(): String? {
        return sharedPreferences.getString(authTokenKey, null)
    }

    private fun clearAuthToken() {
        sharedPreferences.edit().remove(authTokenKey).apply()
    }
}

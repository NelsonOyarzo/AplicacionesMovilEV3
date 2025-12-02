package com.example.tcgtracker.data.dto

/**
 * DTO for the registration request of a new user.
 * It will contain the information that the user enters in the form.
 */
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

/**
 * DTO for the login request.
 */
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * DTO for the authentication response.
 * Your backend should return something like this (typically a JWT token)
 * after a successful registration or login.
 */
data class AuthResponse(
    val token: String,
    val userId: String,
    val username: String
)

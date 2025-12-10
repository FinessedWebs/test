package com.example.paymyfines22.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class SignupRequest(
    val fullName: String,
    val email: String,
    val idNumber: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String?,
    val fullName: String?,
    val email: String?,
    val idNumber: String?
)

interface AuthApi {
    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<Unit>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
}
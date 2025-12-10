package com.example.paymyfines22

import com.example.paymyfines22.api.SignupRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

// 🔹 Define endpoints for the PayMyFines QA API
interface InfringementApi {

    // 🔸 Create session token
    @POST("Session")
    suspend fun createSession(
        @Body credentials: Map<String, String>
    ): SessionResponse

    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<Unit>

    @POST("auth/login")
    suspend fun login(@Body credentials: Map<String, String>): Response<LoginResponse>



    // 🔸 Get infringements by ID number
    @GET("Infringement/idNumber")
    suspend fun getByIdNumber(
        @Query("idType") idType: String,
        @Query("idNumber") idNumber: String,
        @Query("requestId") requestId: Int,
        @Query("includeCharges") includeCharges: Boolean,
        @Header("Authorization") authorization: String
    ): InfringementResponse
}

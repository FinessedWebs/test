package com.example.paymyfines22.api

import com.example.paymyfines22.InfringementResponse
import retrofit2.http.GET
import retrofit2.http.Header

interface BackendApi {

    @GET("infringements")
    suspend fun getInfringements(
        @Header("Authorization") authorization: String
    ): InfringementResponse
}

package com.vicente.cineplus.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("auth/me")
    suspend fun me(@Header("Authorization") token: String): UserResponse
}

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String, val user: UserResponse)
data class UserResponse(val id: String, val email: String, val name: String?)
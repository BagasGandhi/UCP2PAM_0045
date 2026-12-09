package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.DataRegister
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.modeldata.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AccountApiService {

    @POST("register")
    suspend fun postDaftar(
        @Body dataRegister: DataRegister
    ): Response<Void>

    @POST("login")
    suspend fun postMasuk(
        @Body dataLogin: LoginRequest
    ): Response<LoginResponse>
}
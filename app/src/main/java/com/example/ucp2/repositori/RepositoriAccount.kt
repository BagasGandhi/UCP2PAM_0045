package com.example.ucp2.repositori

import com.example.ucp2.apiservice.AccountApiService
import com.example.ucp2.modeldata.DataRegister
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.modeldata.LoginResponse
import retrofit2.Response

interface RepositoriAccount {
    suspend fun register(data: DataRegister): Response<Unit>
    suspend fun login(data: LoginRequest): Response<LoginResponse>
}

class RepositoriAccountJaringan(
    private val service: AccountApiService
) : RepositoriAccount {
    override suspend fun register(data: DataRegister) = service.postDaftar(data)
    override suspend fun login(data: LoginRequest) = service.postMasuk(data)
}
package com.example.ucp2.repositori

import com.example.ucp2.apiservice.HewanApiService
import com.example.ucp2.modeldata.HewanDetailResponse
import com.example.ucp2.modeldata.HewanRequest
import com.example.ucp2.modeldata.HewanResponse
import retrofit2.Response

interface RepositoriHewan {
    suspend fun ambilSemua(): HewanResponse
    suspend fun ambilSatu(id: Int): HewanDetailResponse
    suspend fun tambah(body: HewanRequest): Response<HewanDetailResponse>
    suspend fun ubah(id: Int, body: HewanRequest): Response<HewanDetailResponse>
    suspend fun hapus(id: Int): Response<Unit>
}

class RepositoriHewanJaringan(
    private val service: HewanApiService
) : RepositoriHewan {
    override suspend fun ambilSemua() = service.getHewan()
    override suspend fun ambilSatu(id: Int) = service.getSatuHewan(id)
    override suspend fun tambah(body: HewanRequest) = service.postHewan(body)
    override suspend fun ubah(id: Int, body: HewanRequest) = service.editSatuHewan(id, body)
    override suspend fun hapus(id: Int) = service.hapusSatuHewan(id)
}
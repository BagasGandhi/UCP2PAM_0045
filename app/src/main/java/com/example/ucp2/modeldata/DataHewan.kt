package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataHewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggal_lahir: String? = null,
    val harga: Int = 0,
    val status: String = "tersedia"
)

@Serializable
data class HewanRequest(
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

@Serializable
data class HewanResponse(
    val success: Boolean = false,
    val message: String = "",
    val data: List<DataHewan> = emptyList()
)

@Serializable
data class HewanDetailResponse(
    val success: Boolean = false,
    val message: String = "",
    val data: DataHewan = DataHewan()
)
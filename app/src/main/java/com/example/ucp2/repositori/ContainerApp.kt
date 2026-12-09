package com.example.ucp2.repositori

import android.app.Application
import android.content.Context
import com.example.ucp2.apiservice.AccountApiService
import com.example.ucp2.apiservice.AuthInterceptor
import com.example.ucp2.apiservice.HewanApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface AppContainer {
    val tokenManager: TokenManager
    val repositoriAccount: RepositoriAccount
    val repositoriHewan: RepositoriHewan
}

class ContainerTernak(context: Context) : AppContainer {

    private val baseUrl = "http://10.0.2.2:3000/api/v1/"

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    override val tokenManager = TokenManager(context.applicationContext)

    private val okHttp = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenManager))
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
            redactHeader("Authorization")
        })
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttp)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    override val repositoriAccount: RepositoriAccount by lazy {
        RepositoriAccountJaringan(retrofit.create(AccountApiService::class.java))
    }

    override val repositoriHewan: RepositoriHewan by lazy {
        RepositoriHewanJaringan(retrofit.create(HewanApiService::class.java))
    }
}

class AplikasiTernak : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = ContainerTernak(this)
    }
}
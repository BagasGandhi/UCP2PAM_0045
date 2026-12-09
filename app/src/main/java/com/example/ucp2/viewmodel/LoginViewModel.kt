package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.ErrorResponse
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.repositori.RepositoriAccount
import com.example.ucp2.repositori.TokenManager
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.io.IOException

sealed interface StatusLogin {
    object Diam : StatusLogin
    object Memuat : StatusLogin
    object Berhasil : StatusLogin
    data class Gagal(val pesan: String) : StatusLogin
}

class LoginViewModel(
    private val repositoriAccount: RepositoriAccount,
    private val tokenManager: TokenManager
) : ViewModel() {

    var email by mutableStateOf("")
    var password by mutableStateOf("")

    var status: StatusLogin by mutableStateOf(StatusLogin.Diam)
        private set

    fun login() {
        if (email.isBlank() || password.isBlank()) {
            status = StatusLogin.Gagal("Email dan password wajib diisi")
            return
        }
        viewModelScope.launch {
            status = StatusLogin.Memuat
            status = try {
                val respons = repositoriAccount.login(LoginRequest(email.trim(), password))
                if (respons.isSuccessful) {
                    val body = respons.body()
                    if (body != null && body.token.isNotBlank()) {
                        tokenManager.simpanSesi(body.token, body.user.username)
                        StatusLogin.Berhasil
                    } else {
                        StatusLogin.Gagal("Respons server tidak valid")
                    }
                } else {
                    StatusLogin.Gagal(bacaPesanError(respons.errorBody()?.string()))
                }
            } catch (e: IOException) {
                StatusLogin.Gagal("Tidak dapat terhubung ke server. Periksa koneksi dan alamat server.")
            } catch (e: Exception) {
                StatusLogin.Gagal("Terjadi kesalahan: ${e.message}")
            }
        }
    }

    fun resetStatus() {
        status = StatusLogin.Diam
    }

    private fun bacaPesanError(mentah: String?): String {
        if (mentah.isNullOrBlank()) return "Login gagal"
        return try {
            Json { ignoreUnknownKeys = true }
                .decodeFromString<ErrorResponse>(mentah).message
                .ifBlank { "Login gagal" }
        } catch (e: Exception) {
            "Login gagal"
        }
    }
}
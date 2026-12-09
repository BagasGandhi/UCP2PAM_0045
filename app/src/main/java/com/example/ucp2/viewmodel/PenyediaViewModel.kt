package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.repositori.AplikasiTernak

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            LoginViewModel(
                aplikasiTernak().container.repositoriAccount,
                aplikasiTernak().container.tokenManager
            )
        }
    }
}

fun CreationExtras.aplikasiTernak(): AplikasiTernak =
    this[APPLICATION_KEY] as AplikasiTernak
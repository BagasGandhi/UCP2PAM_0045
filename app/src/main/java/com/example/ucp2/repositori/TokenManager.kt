package com.example.ucp2.repositori

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "sesi_ternak")

class TokenManager(private val context: Context) {

    companion object {
        private val KUNCI_TOKEN = stringPreferencesKey("token_jwt")
        private val KUNCI_USERNAME = stringPreferencesKey("username")
    }

    suspend fun simpanSesi(token: String, username: String) {
        context.dataStore.edit { pref ->
            pref[KUNCI_TOKEN] = token
            pref[KUNCI_USERNAME] = username
        }
    }

    suspend fun getToken(): String? {
        return context.dataStore.data.map { it[KUNCI_TOKEN] }.first()
    }

    suspend fun getUsername(): String? {
        return context.dataStore.data.map { it[KUNCI_USERNAME] }.first()
    }

    suspend fun hapusSesi() {
        context.dataStore.edit { it.clear() }
    }
}
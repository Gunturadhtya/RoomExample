package com.gntr.roomexample.data.repository

import kotlinx.coroutines.flow.Flow

interface ApiKeyRepository {
    val apiKey: Flow<String?>

    suspend fun saveApiKey(key: String)
}
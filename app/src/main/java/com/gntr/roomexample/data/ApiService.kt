package com.gntr.roomexample.data

import io.ktor.client.request.*
import io.ktor.client.statement.*

class ApiService {
    private val client = NetworkModule.client

    suspend fun getGenericEndpoint(apiKey: String, endpoint: String): String {
        require(apiKey.isNotBlank()) { "API Key cannot be empty" }
        val baseUrl = "https://${apiKey}.mockapi.io/api/v1"
        return client.get("$baseUrl/$endpoint").bodyAsText()
    }
}
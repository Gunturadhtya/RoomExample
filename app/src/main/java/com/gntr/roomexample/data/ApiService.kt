package com.gntr.roomexample.data

import com.gntr.roomexample.BuildConfig
import io.ktor.client.request.*
import io.ktor.client.statement.*

class ApiService {
    private val client = NetworkModule.client
    private val baseUrl = "https://${BuildConfig.API_KEY}.mockapi.io/api/v1"
    
    suspend fun getGenericEndpoint(endpoint: String): String {
        return client.get("$baseUrl/$endpoint").bodyAsText()
    }
}

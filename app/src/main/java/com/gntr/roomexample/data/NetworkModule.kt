package com.gntr.roomexample.data

import com.hypercubetools.ktor.moshi.moshi
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation

object NetworkModule {
    val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            moshi(moshi)
        }
    }
}

package com.gntr.roomexample

import android.app.Application
import com.gntr.roomexample.data.local.AppDatabase
import com.gntr.roomexample.data.repository.ApiKeyRepositoryImpl
import com.gntr.roomexample.data.repository.RequestLogRepositoryImpl

class RoomExampleApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val requestLogRepository by lazy { RequestLogRepositoryImpl(database.requestLogDao()) }
    val apiKeyRepository by lazy { ApiKeyRepositoryImpl(database.apiKeyDao()) }
}
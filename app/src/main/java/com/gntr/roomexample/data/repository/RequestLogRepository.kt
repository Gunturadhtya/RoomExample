package com.gntr.roomexample.data.repository

import com.gntr.roomexample.data.local.entity.RequestLog
import kotlinx.coroutines.flow.Flow

interface RequestLogRepository {
    val allLogs: Flow<List<RequestLog>>
    suspend fun insertLog(log: RequestLog)
    suspend fun clearLogs()
}
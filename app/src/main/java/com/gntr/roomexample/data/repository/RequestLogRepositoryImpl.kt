package com.gntr.roomexample.data.repository

import com.gntr.roomexample.data.local.dao.RequestLogDao
import com.gntr.roomexample.data.local.entity.RequestLog
import kotlinx.coroutines.flow.Flow

class RequestLogRepositoryImpl(
    private val requestLogDao: RequestLogDao
) : RequestLogRepository {
    override val allLogs: Flow<List<RequestLog>> = requestLogDao.getAllLogs()

    override suspend fun insertLog(log: RequestLog) {
        requestLogDao.insertLog(log)
    }

    override suspend fun clearLogs() {
        requestLogDao.clearAll()
    }
}
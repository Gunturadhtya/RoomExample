package com.gntr.roomexample.data.repository

import com.gntr.roomexample.data.local.dao.ApiKeyDao
import com.gntr.roomexample.data.local.entity.ApiKey
import kotlinx.coroutines.flow.Flow

class ApiKeyRepositoryImpl(private val apiKeyDao: ApiKeyDao) : ApiKeyRepository{
    override val apiKey: Flow<String?> = apiKeyDao.getApiKey()

    override suspend fun saveApiKey(key: String) {
        apiKeyDao.insertApiKey(ApiKey(key = key))
    }
}
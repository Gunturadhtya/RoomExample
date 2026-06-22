package com.gntr.roomexample.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.gntr.roomexample.data.local.entity.ApiKey
import kotlinx.coroutines.flow.Flow

@Dao
interface ApiKeyDao {
    @Query("SELECT key FROM api_keys ORDER BY lastUsed DESC LIMIT 1")
    fun getApiKey(): Flow<String?>

    @Upsert
    suspend fun insertApiKey(apiKey: ApiKey)
}
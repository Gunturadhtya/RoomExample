package com.gntr.roomexample.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.gntr.roomexample.data.local.entity.RequestLog
import kotlinx.coroutines.flow.Flow

@Dao
interface RequestLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: RequestLog)

    @Query("SELECT * FROM request_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<RequestLog>>

    @Query("DELETE FROM request_logs")
    suspend fun clearAll()
}
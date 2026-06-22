package com.gntr.roomexample.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(tableName = "request_logs")
data class RequestLog(
    @PrimaryKey
    val timestamp: Long = System.currentTimeMillis(),
    val endpoint: String,
    val isSuccess: Boolean,
    val response: String
) {
    val formattedTime: String
        get() = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(timestamp))
}

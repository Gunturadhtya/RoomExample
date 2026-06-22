package com.gntr.roomexample.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(
    tableName = "request_logs",
    foreignKeys = [
        ForeignKey(
            entity = ApiKey::class,
            parentColumns = ["key"],
            childColumns = ["apiKey"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["apiKey"])]
)
data class RequestLog(
    @PrimaryKey
    val timestamp: Long = System.currentTimeMillis(),
    val apiKey: String,
    val endpoint: String,
    val isSuccess: Boolean,
    val response: String
) {
    val formattedTime: String
        get() = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(timestamp))

    val extractedId: String
        get() = endpoint.split("/").getOrNull(1) ?: ""
}
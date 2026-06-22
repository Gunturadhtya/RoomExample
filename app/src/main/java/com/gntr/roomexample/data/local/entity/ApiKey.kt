package com.gntr.roomexample.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "api_keys")
data class ApiKey(
    @PrimaryKey
    val key: String,
    val lastUsed: Long = System.currentTimeMillis()
)
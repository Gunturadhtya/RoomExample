package com.gntr.roomexample.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.gntr.roomexample.data.local.dao.ApiKeyDao
import com.gntr.roomexample.data.local.dao.RequestLogDao
import com.gntr.roomexample.data.local.entity.ApiKey
import com.gntr.roomexample.data.local.entity.RequestLog

@Database(entities = [RequestLog::class, ApiKey::class], version = 4, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun requestLogDao(): RequestLogDao
    abstract fun apiKeyDao(): ApiKeyDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
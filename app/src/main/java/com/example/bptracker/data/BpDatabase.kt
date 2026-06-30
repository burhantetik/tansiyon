package com.example.bptracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BpReading::class], version = 1, exportSchema = false)
abstract class BpDatabase : RoomDatabase() {
    abstract fun bpDao(): BpDao

    companion object {
        @Volatile private var INSTANCE: BpDatabase? = null

        fun getInstance(context: Context): BpDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BpDatabase::class.java,
                    "bp_tracker.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

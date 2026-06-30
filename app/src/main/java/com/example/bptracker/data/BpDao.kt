package com.example.bptracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BpDao {
    @Query("SELECT * FROM bp_readings ORDER BY timestamp DESC")
    fun getAll(): Flow<List<BpReading>>

    @Query("SELECT * FROM bp_readings WHERE id = :id")
    suspend fun getById(id: Long): BpReading?

    @Insert
    suspend fun insert(reading: BpReading): Long

    @Update
    suspend fun update(reading: BpReading)

    @Delete
    suspend fun delete(reading: BpReading)
}

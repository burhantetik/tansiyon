package com.example.bptracker.data

import kotlinx.coroutines.flow.Flow

class BpRepository(private val dao: BpDao) {
    val allReadings: Flow<List<BpReading>> = dao.getAll()

    suspend fun getById(id: Long): BpReading? = dao.getById(id)

    suspend fun save(reading: BpReading): Long {
        return if (reading.id == 0L) {
            dao.insert(reading)
        } else {
            dao.update(reading)
            reading.id
        }
    }

    suspend fun delete(reading: BpReading) = dao.delete(reading)
}

package com.example.bptracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bptracker.data.BpDatabase
import com.example.bptracker.data.BpReading
import com.example.bptracker.data.BpRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BpViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BpRepository(BpDatabase.getInstance(application).bpDao())

    val readings: StateFlow<List<BpReading>> = repository.allReadings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun save(reading: BpReading, onSaved: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = repository.save(reading)
            onSaved(id)
        }
    }

    fun delete(reading: BpReading) {
        viewModelScope.launch { repository.delete(reading) }
    }

    suspend fun getById(id: Long): BpReading? = repository.getById(id)
}

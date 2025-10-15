package com.example.conference.data.repository

import com.example.conference.data.Conference
import com.example.conference.data.api.ConferenceApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface ConferenceRepository {
    suspend fun getConferences(): Flow<List<Conference>>
    suspend fun getConferenceById(id: String): Flow<Conference?>
}

class ConferenceRepositoryImpl(
    private val apiService: ConferenceApiService
) : ConferenceRepository {

    override suspend fun getConferences(): Flow<List<Conference>> = flow {
        try {
            val response = apiService.getConferences()
            if (response.success && response.data != null) {
                emit(response.data)
            } else {
                println("API Error: ${response.message}")
                emit(emptyList())
            }
        } catch (e: Exception) {
            println("Repository Error: ${e.message}")
            e.printStackTrace()
            emit(emptyList())
        }
    }

    override suspend fun getConferenceById(id: String): Flow<Conference?> = flow {
        try {
            val response = apiService.getConferenceById(id)
            if (response.success && response.data != null) {
                emit(response.data)
            } else {
                println("API Error: ${response.message}")
                emit(null)
            }
        } catch (e: Exception) {
            println("Repository Error: ${e.message}")
            e.printStackTrace()
            emit(null)
        }
    }
}
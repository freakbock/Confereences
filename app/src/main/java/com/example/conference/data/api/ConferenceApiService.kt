package com.example.conference.data.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

interface ConferenceApiService {
    suspend fun getConferences(): ApiResponse<List<com.example.conference.data.Conference>>
    suspend fun getConferenceById(id: String): ApiResponse<com.example.conference.data.Conference?>
}

class ConferenceApiServiceImpl(
    private val httpClient: HttpClient
) : ConferenceApiService {

    companion object {
        private const val BASE_URL = "https://partnerkin.com/api_ios_test"
        private const val API_KEY = "DMwdj29q@S29shslok2"
    }

    override suspend fun getConferences(): ApiResponse<List<com.example.conference.data.Conference>> {
        return try {
            val response = httpClient.get("$BASE_URL/list") {
                parameter("api_key", API_KEY)
            }
            val apiResponse = response.body<com.example.conference.data.api.PartnerkinApiResponse>()
            
            if (apiResponse.error == null && apiResponse.data != null) {
                val conferences = apiResponse.data.result.map { item ->
                    val conf = item.conference
                    com.example.conference.data.Conference(
                        id = conf.id.toString(),
                        name = conf.name,
                        date = conf.start_date,
                        location = "${conf.city}, ${conf.country}",
                        description = "Конференция ${conf.name} в ${conf.city}, ${conf.country}. Дата: ${conf.start_date}",
                        imageUrl = conf.image.url,
                        sessions = emptyList(),
                        speakers = emptyList(),
                        categories = conf.categories.map { category ->
                            com.example.conference.data.Category(
                                id = category.id,
                                name = category.name,
                                url = category.url
                            )
                        },
                        status = conf.status,
                        statusTitle = conf.status_title
                    )
                }
                
                com.example.conference.data.api.ApiResponse(
                    data = conferences,
                    success = true,
                    message = null
                )
            } else {
                com.example.conference.data.api.ApiResponse(
                    data = emptyList(),
                    success = false,
                    message = apiResponse.error ?: "Unknown error"
                )
            }
        } catch (e: Exception) {
            println("API Error: ${e.message}")
            e.printStackTrace()
            com.example.conference.data.api.ApiResponse(
                data = emptyList(),
                success = false,
                message = e.message ?: "Unknown error"
            )
        }
    }

    override suspend fun getConferenceById(id: String): ApiResponse<com.example.conference.data.Conference?> {
        return try {
            val response = httpClient.get("$BASE_URL/view") {
                parameter("api_key", API_KEY)
                parameter("id", id)
            }
            val apiResponse = response.body<com.example.conference.data.api.PartnerkinDetailApiResponse>()
            
            if (apiResponse.error == null && apiResponse.data != null) {
                val conf = apiResponse.data
                val conference = com.example.conference.data.Conference(
                    id = conf.id.toString(),
                    name = conf.name,
                    date = conf.start_date,
                    location = "${conf.city}, ${conf.country}",
                    description = conf.about ?: "Конференция ${conf.name} в ${conf.city}, ${conf.country}. Дата: ${conf.start_date}",
                    imageUrl = conf.image.url,
                    sessions = emptyList(), // Пока нет данных о сессиях
                    speakers = emptyList(),  // Пока нет данных о спикерах
                    categories = conf.categories.map { category ->
                        com.example.conference.data.Category(
                            id = category.id,
                            name = category.name,
                            url = category.url
                        )
                    },
                    status = conf.status,
                    statusTitle = conf.status_title
                )
                
                com.example.conference.data.api.ApiResponse(
                    data = conference,
                    success = true,
                    message = null
                )
            } else {
                com.example.conference.data.api.ApiResponse(
                    data = null,
                    success = false,
                    message = apiResponse.error ?: "Unknown error"
                )
            }
        } catch (e: Exception) {
            println("Detail API Error: ${e.message}")
            e.printStackTrace()
            com.example.conference.data.api.ApiResponse(
                data = null,
                success = false,
                message = e.message ?: "Unknown error"
            )
        }
    }
}

fun createHttpClient(): HttpClient {
    return HttpClient {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            })
        }
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.ALL
        }
    }
}

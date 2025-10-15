package com.example.conference.data.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class ApiTestResponse(
    val data: List<Map<String, String>>? = null,
    val success: Boolean? = null,
    val message: String? = null,
    val status: String? = null
)

suspend fun testApi(): String {
    val client = HttpClient {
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
    
    return try {
        val response = client.get("https://partnerkin.com/api_ios_test/list") {
            parameter("api_key", "DMwdj29q@S29shslok2")
        }
        val body = response.body<String>()
        println("Raw API Response: $body")
        body
    } catch (e: Exception) {
        println("API Test Error: ${e.message}")
        e.printStackTrace()
        "Error: ${e.message}"
    } finally {
        client.close()
    }
}

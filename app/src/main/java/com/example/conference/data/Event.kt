package com.example.conference.data

import kotlinx.serialization.Serializable

@Serializable
data class Conference(
    val id: String,
    val name: String,
    val date: String,
    val location: String,
    val description: String,
    val imageUrl: String? = null,
    val sessions: List<Session> = emptyList(),
    val speakers: List<Speaker> = emptyList(),
    val categories: List<Category> = emptyList(),
    val status: String? = null,
    val statusTitle: String? = null
)

@Serializable
data class Category(
    val id: Int,
    val name: String,
    val url: String
)

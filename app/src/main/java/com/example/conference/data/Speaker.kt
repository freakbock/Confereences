package com.example.conference.data

import kotlinx.serialization.Serializable

@Serializable
data class Speaker(
    val id: String,
    val name: String,
    val title: String,
    val company: String,
    val bio: String,
    val imageUrl: String
)

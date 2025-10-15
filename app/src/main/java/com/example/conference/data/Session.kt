package com.example.conference.data

import kotlinx.serialization.Serializable

@Serializable
data class Session(
    val id: String,
    val title: String,
    val description: String,
    val speakerId: String,
    val startTime: String,
    val endTime: String,
    val location: String
)

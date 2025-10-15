package com.example.conference.data.api

import kotlinx.serialization.Serializable

@Serializable
data class PartnerkinApiResponse(
    val error: String? = null,
    val data: ApiData? = null
)

@Serializable
data class PartnerkinDetailApiResponse(
    val error: String? = null,
    val data: ConferenceData? = null
)

@Serializable
data class ApiData(
    val counts: Int,
    val pagination: Pagination,
    val result: List<ConferenceItem>
)

@Serializable
data class Pagination(
    val page_size: Int,
    val current_page: Int
)

@Serializable
data class ConferenceItem(
    val view_type: Int,
    val conference: ConferenceData
)

@Serializable
data class ConferenceData(
    val id: Int,
    val name: String,
    val format: String,
    val status: String,
    val status_title: String,
    val url: String,
    val image: ConferenceImage,
    val rating: String? = null,
    val start_date: String,
    val end_date: String,
    val oneday: Int,
    val custom_date: String? = null,
    val country_id: Int,
    val country: String,
    val city_id: Int,
    val city: String,
    val categories: List<Category>,
    val type_id: Int,
    val type: ConferenceType,
    val register_url: String? = null,
    val about: String? = null
)

@Serializable
data class ConferenceImage(
    val id: String,
    val url: String,
    val preview: String,
    val placeholder_color: String? = null,
    val width: Int,
    val height: Int
)

@Serializable
data class Category(
    val id: Int,
    val name: String,
    val url: String
)

@Serializable
data class ConferenceType(
    val id: Int,
    val name: String
)

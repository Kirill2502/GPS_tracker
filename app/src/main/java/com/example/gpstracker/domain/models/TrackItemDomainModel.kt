package com.example.gpstracker.domain.models

data class TrackItemDomainModel(
    val id: Int?,
    val time: String,
    val date: String,
    val distance: String,
    val velocity: String,
    val geoPoints: String
)

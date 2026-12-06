package com.example.gpstracker.data.mappers

import com.example.gpstracker.data.room.TrackItemEntity
import com.example.gpstracker.domain.models.TrackItemDomainModel

fun TrackItemDomainModel.toEntity(): TrackItemEntity{
    return TrackItemEntity(
        id = id,
        time = time,
        date = date,
        distance = distance,
        velocity = velocity,
        geoPoints = geoPoints
    )
}
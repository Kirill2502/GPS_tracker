package com.example.gpstracker.domain.repository

import com.example.gpstracker.domain.models.TrackItemDomainModel
import kotlinx.coroutines.flow.Flow

interface DbRepository {
    suspend fun insertTrack(track: TrackItemDomainModel)

    suspend fun updateTrack(track: TrackItemDomainModel)

    suspend fun deleteTrack(track: TrackItemDomainModel)

    fun getAllTracks(): Flow<List<TrackItemDomainModel>>

}
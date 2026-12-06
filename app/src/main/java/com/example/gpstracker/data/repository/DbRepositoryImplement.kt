package com.example.gpstracker.data.repository

import com.example.gpstracker.data.mappers.toDomain
import com.example.gpstracker.data.room.MyDao
import com.example.gpstracker.data.mappers.toEntity
import com.example.gpstracker.domain.models.TrackItemDomainModel
import com.example.gpstracker.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DbRepositoryImplement(val mainDao: MyDao): DbRepository {
    override suspend fun insertTrack(track: TrackItemDomainModel) {
        mainDao.insertTrack(track.toEntity())
    }

    override suspend fun updateTrack(track: TrackItemDomainModel) {
        mainDao.updateTrack(track.toEntity())
    }

    override suspend fun deleteTrack(track: TrackItemDomainModel) {
        mainDao.deleteTrack(track.toEntity())
    }

    override fun getAllTracks(): Flow<List<TrackItemDomainModel>> {
        return mainDao.getAllTracks().map {list->
            list.map { it.toDomain() }
        }
    }

}
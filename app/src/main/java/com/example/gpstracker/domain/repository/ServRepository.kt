package com.example.gpstracker.domain.repository

import com.example.gpstracker.domain.models.LocationDataDomainModel
import kotlinx.coroutines.flow.Flow

interface ServRepository {

    fun getLocationUpdates(): Flow<LocationDataDomainModel>

    //val isTracking: Boolean
}
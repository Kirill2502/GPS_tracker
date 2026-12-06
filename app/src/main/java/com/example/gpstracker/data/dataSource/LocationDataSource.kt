package com.example.gpstracker.data.dataSource

import com.example.gpstracker.domain.models.LocationDataDomainModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationDataSource @Inject constructor() {

    private val _locationFlow = MutableStateFlow(
        LocationDataDomainModel(0f, 0f, 0f, "")
    )

    val locationFlow: Flow<LocationDataDomainModel> = _locationFlow.asStateFlow()

     fun emitLocation(velocity: Float, distance: Float, averageSpeed: Float, geoPointsString: String) {
        _locationFlow.value = LocationDataDomainModel(velocity, distance, averageSpeed, geoPointsString)
    }
}
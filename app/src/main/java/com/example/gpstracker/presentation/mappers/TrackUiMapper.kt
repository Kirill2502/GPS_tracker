package com.example.gpstracker.presentation.mappers

import java.util.Locale
import com.example.gpstracker.domain.models.TrackItemDomainModel
import com.example.gpstracker.presentation.models.TrackItemUiModel

/**
 * Маппер для преобразования Domain-модели в UI-модель.
 * Вынесен отдельно, чтобы не захламлять ViewModel.
 */
fun TrackItemDomainModel.toUiModel(): TrackItemUiModel {
    val distanceAsDouble = this.distance.toDoubleOrNull()
    val formattedDistance = distanceAsDouble?.let {
        String.format(Locale.getDefault(),"%.1f",it)
    }?:this.distance
    return TrackItemUiModel(
        id = this.id,
        time = this.time,
        date = this.date,
        distance = formattedDistance,
        velocity = this.velocity
    )
}
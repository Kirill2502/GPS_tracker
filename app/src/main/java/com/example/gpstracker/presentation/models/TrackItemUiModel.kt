/**
 * UI-модель для экрана истории.
 * Содержит только те данные, которые нужны для отображения карточки.
 * Не зависит от бизнес-логики (Domain) или базы данных.
 */
package com.example.gpstracker.presentation.models

data class TrackItemUiModel(
    val id: Int?,
    val time: String,
    val date: String,
    val distance: String,
    val velocity: String
)

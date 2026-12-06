/**
 * Экран истории треков (Compose).
 *
 * Отвечает исключительно за отрисовку UI (список карточек или заглушку).
 * Не содержит логики работы с БД или навигацией.
 * Данные и обработчики событий передаются сверху (State Hoisting).
 */
package com.example.gpstracker.presentation.compose.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.gpstracker.R
import com.example.gpstracker.presentation.compose.components.dialogs.DeleteTrackDialog
import com.example.gpstracker.presentation.compose.components.items.TrackItemCard
import com.example.gpstracker.presentation.compose.theme.Dimens
import com.example.gpstracker.presentation.models.TrackItemUiModel

@Composable
fun TracksScreen(
    tracks: List<TrackItemUiModel>,
    onItemClick: (TrackItemUiModel) -> Unit,
    onDeleteClick: (TrackItemUiModel) -> Unit
) {
    // Храним трек, который хотим удалить. Если null — диалог закрыт.
    // remember нужен, чтобы значение не сбрасывалось при перерисовке экрана.
    var trackToDelete by remember { mutableStateOf<TrackItemUiModel?>(null) }
    // Если список пуст, показываем заглушку
    if (tracks.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(id = R.string.empty_tracks_list),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.outline
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(Dimens.PaddingMedium),
            verticalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium)// Отступ между карточками
        ) {
            items(
                items = tracks,
                key = { track -> track.id ?: track.hashCode() }
                // key нужен для оптимизации перерисовки (как id в DiffUtil)
            ) { track ->
                // Вызываем карточку для каждого элемента списка
                TrackItemCard(
                    track = track,
                    onClick = { onItemClick(track) },
                    onDeleteClick = { trackToDelete = track }
                )
            }
        }
    }
    //Если в переменной trackToDelete что-то есть (не null),
    // значит, пользователь нажал на корзину. Покажи диалог.
    if (trackToDelete != null) {
        DeleteTrackDialog(
            // Если нажали "Удалить":
            onConfirm = {
                onDeleteClick(trackToDelete!!)// Передаем трек наверх
                trackToDelete = null          // Меняем состояние -> диалог закрывается
            },
            onDismiss = {
                trackToDelete = null          // Меняем состояние -> диалог закрывается
            }
        )
    }

}
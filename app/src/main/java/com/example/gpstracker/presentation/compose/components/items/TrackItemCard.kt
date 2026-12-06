package com.example.gpstracker.presentation.compose.components.items

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.gpstracker.R
import com.example.gpstracker.presentation.models.TrackItemUiModel
import com.example.gpstracker.presentation.compose.theme.Dimens

@Composable
fun TrackItemCard(
    track: TrackItemUiModel,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },// Делаем всю карточку кликабельной
        colors = CardDefaults.cardColors(
            // Берем цвет поверхности из текущей темы (светлый/темный)
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.CardElevation)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.PaddingLarge),// Внутренние отступы карточки
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Левая колонка: Дата, Скорость, Время
            Column(
                modifier = Modifier.weight(1f)// Занимает всё доступное пространство
            ) {
                Text(
                    text = track.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                // height(8.dp) - создает вертикальный отступ высотой 8dp.
                Spacer(modifier = Modifier.height(Dimens.PaddingMedium))
                // Строка со скоростью (снова Row)
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Speed,// Иконка спидометра из стандартного набора
                        contentDescription = stringResource(R.string.speed_icon_desc),
                        modifier = Modifier.size(Dimens.IconSizeSmall),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
                    Text(
                        text = stringResource(R.string.speed_format, track.velocity),
                        style = MaterialTheme.typography.bodyMedium// Стандартный шрифт для текста
                    )
                }
                // Вертикальный отступ 4dp между строкой скорости и строкой времени
                Spacer(modifier = Modifier.height(Dimens.PaddingSmall))
                // Строка со временем
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Timer,// Иконка таймера
                        contentDescription = stringResource(R.string.time_icon_desc),
                        modifier = Modifier.size(Dimens.IconSizeSmall),
                        tint = MaterialTheme.colorScheme.secondary// secondary - второй цвет темы (акцентный)
                    )
                    Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
                    Text(
                        text = track.time,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            // Правая колонка: Дистанция и Кнопка удаления
            Column(
                horizontalAlignment = Alignment.End, // прижать содержимое (дистанцию и корзину) к правому краю колонки.
                verticalArrangement = Arrangement.SpaceBetween, //прижать первый элемент (дистанцию) к верху, а последний (корзину) к низу.
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = stringResource(R.string.distance_format, track.distance),
                    // copy() позволяет скопировать стандартный стиль (titleMedium) и переопределить одну настройку (сделать жирным)
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                // Отступ между дистанцией и кнопкой удаления
                Spacer(modifier = Modifier.height(Dimens.PaddingMedium))
                // IconButton - это готовая кликабельная иконка
                IconButton(onClick = onDeleteClick) {
                    Icon(
                        imageVector = Icons.Default.Delete,// Иконка корзины
                        contentDescription = stringResource(R.string.delete_track),
                        tint = MaterialTheme.colorScheme.error// error - красный цвет из темы (для удаления)
                    )
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun TrackItemCardPreview() {
    MaterialTheme {
        TrackItemCard(
            track = TrackItemUiModel(
                1, "10:00", "12.10.2023",
                "5.0", "15.0"
            ),
            onClick = {},
            onDeleteClick = {}
        )
    }
}
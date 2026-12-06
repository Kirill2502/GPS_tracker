package com.example.gpstracker.presentation.compose.components.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.gpstracker.R

@Composable
fun DeleteTrackDialog(
    // 1. Принимаем просто лямбды действий
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
// Если кликнули мимо окна или нажали "Назад", закрываем диалог (обнуляем переменную)
        onDismissRequest = onDismiss,

        title = { Text(text = stringResource(R.string.delete_track_title)) },

        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(
                    stringResource(R.string.delete_track),
                    color = MaterialTheme.colorScheme.error
                )
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

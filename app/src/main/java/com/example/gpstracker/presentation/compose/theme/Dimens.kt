/**
 * Дизайн-токены для UI-слоя (Compose).
 *
 * Содержит стандартизированные размеры отступов, иконок и теней.
 * Использование констант вместо хардкода (например, 16.dp) обеспечивает
 * визуальную консистентность приложения и позволяет легко менять
 * размеры во всем проекте из одного места (принцип DRY).
 */
package com.example.gpstracker.presentation.compose.theme

import androidx.compose.ui.unit.dp

object Dimens {
    val PaddingSmall = 4.dp
    val PaddingMedium = 8.dp
    val PaddingLarge = 16.dp


    val CornerLarge = 16.dp

    val IconSizeSmall = 16.dp
    val CardElevation = 2.dp
}
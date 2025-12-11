package com.nutritionhelper.ui.profile.data

import java.util.Date

// Модель данных уведомления
data class NotificationData(
    val id: String,
    val title: String,
    val message: String,
    val time: Date,
    val isRead: Boolean = false,
    val type: NotificationType = NotificationType.INFO
)

// Типы уведомлений
enum class NotificationType {
    INFO,
    SUCCESS,
    WARNING,
    ERROR
}


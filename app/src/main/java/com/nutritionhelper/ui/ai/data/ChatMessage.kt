package com.nutritionhelper.ui.ai.data

// Модель данных сообщения в чате
data class ChatMessage(
    val id: String,
    val text: String,
    val isFromUser: Boolean, // true = от пользователя, false = от ИИ
    val timestamp: Long = System.currentTimeMillis()
)










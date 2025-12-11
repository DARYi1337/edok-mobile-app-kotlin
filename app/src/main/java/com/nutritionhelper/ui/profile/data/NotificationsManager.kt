package com.nutritionhelper.ui.profile.data

// Менеджер для управления уведомлениями
object NotificationsManager {
    private var notifications: MutableList<NotificationData> = mutableListOf()
    
    // Callback для обновления счетчика
    private var onUnreadCountChanged: ((Int) -> Unit)? = null
    
    // Инициализация с примерными данными
    fun initialize() {
        if (notifications.isEmpty()) {
            notifications = getExampleNotifications().toMutableList()
        }
    }
    
    // Получение всех уведомлений
    fun getAllNotifications(): List<NotificationData> {
        return notifications.toList()
    }
    
    // Получение количества непрочитанных уведомлений
    fun getUnreadCount(): Int {
        return notifications.count { !it.isRead }
    }
    
    // Пометка уведомления как прочитанного
    fun markAsRead(notificationId: String) {
        val notification = notifications.find { it.id == notificationId }
        notification?.let {
            val index = notifications.indexOf(it)
            if (index != -1 && !it.isRead) {
                notifications[index] = it.copy(isRead = true)
                // Уведомляем об изменении счетчика
                onUnreadCountChanged?.invoke(getUnreadCount())
            }
        }
    }
    
    // Установка callback для обновления счетчика
    fun setOnUnreadCountChangedListener(listener: (Int) -> Unit) {
        onUnreadCountChanged = listener
    }
    
    // Удаление callback
    fun removeOnUnreadCountChangedListener() {
        onUnreadCountChanged = null
    }
    
    // Пример данных уведомлений для демонстрации
    private fun getExampleNotifications(): List<NotificationData> {
        val calendar = java.util.Calendar.getInstance()
        val now = java.util.Date()
        
        // Уведомление 1 - 5 минут назад
        calendar.time = now
        calendar.add(java.util.Calendar.MINUTE, -5)
        val notification1 = NotificationData(
            id = "1",
            title = "Новое достижение!",
            message = "Вы достигли своей дневной цели по калориям",
            time = calendar.time,
            isRead = false,
            type = NotificationType.SUCCESS
        )
        
        // Уведомление 2 - 1 час назад
        calendar.time = now
        calendar.add(java.util.Calendar.HOUR, -1)
        val notification2 = NotificationData(
            id = "2",
            title = "Напоминание",
            message = "Не забудьте добавить завтрак в трекер",
            time = calendar.time,
            isRead = false,
            type = NotificationType.INFO
        )
        
        // Уведомление 3 - 3 часа назад
        calendar.time = now
        calendar.add(java.util.Calendar.HOUR, -3)
        val notification3 = NotificationData(
            id = "3",
            title = "Обновление профиля",
            message = "Ваш профиль успешно обновлен",
            time = calendar.time,
            isRead = true,
            type = NotificationType.INFO
        )
        
        // Уведомление 4 - 1 день назад
        calendar.time = now
        calendar.add(java.util.Calendar.DAY_OF_MONTH, -1)
        val notification4 = NotificationData(
            id = "4",
            title = "Еженедельный отчет",
            message = "Ваш еженедельный отчет готов к просмотру",
            time = calendar.time,
            isRead = true,
            type = NotificationType.INFO
        )
        
        // Уведомление 5 - 2 дня назад
        calendar.time = now
        calendar.add(java.util.Calendar.DAY_OF_MONTH, -2)
        val notification5 = NotificationData(
            id = "5",
            title = "Важное уведомление",
            message = "Не забудьте обновить свой вес в профиле",
            time = calendar.time,
            isRead = false,
            type = NotificationType.WARNING
        )
        
        return listOf(
            notification1,
            notification2,
            notification3,
            notification4,
            notification5
        )
    }
    
    // TODO: Реализовать загрузку уведомлений из API
    suspend fun loadNotificationsFromApi() {
        // TODO: Реализовать реальный вызов API
        // Пример:
        // val apiNotifications = notificationsApiService.getNotifications()
        // notifications = apiNotifications.toMutableList()
        // onUnreadCountChanged?.invoke(getUnreadCount())
    }
}


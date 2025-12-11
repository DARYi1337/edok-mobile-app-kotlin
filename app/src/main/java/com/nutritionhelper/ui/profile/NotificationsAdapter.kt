package com.nutritionhelper.ui.profile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nutritionhelper.R
import com.nutritionhelper.ui.profile.data.NotificationData
import com.nutritionhelper.ui.profile.data.NotificationType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Адаптер для списка уведомлений
class NotificationsAdapter(
    private val notifications: List<NotificationData>,
    private val onItemClick: (NotificationData) -> Unit = {}
) : RecyclerView.Adapter<NotificationsAdapter.NotificationViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return NotificationViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        val notification = notifications[position]
        holder.bind(notification)
        
        // Обработчик клика на элемент уведомления
        holder.itemView.setOnClickListener {
            onItemClick(notification)
        }
    }

    override fun getItemCount(): Int = notifications.size

    class NotificationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val icon: ImageView = itemView.findViewById(R.id.ivNotificationIcon)
        private val title: TextView = itemView.findViewById(R.id.tvNotificationTitle)
        private val message: TextView = itemView.findViewById(R.id.tvNotificationMessage)
        private val time: TextView = itemView.findViewById(R.id.tvNotificationTime)

        fun bind(notification: NotificationData) {
            // Установка иконки в зависимости от типа уведомления
            val iconRes = when (notification.type) {
                NotificationType.INFO -> android.R.drawable.ic_dialog_info
                NotificationType.SUCCESS -> android.R.drawable.ic_dialog_alert
                NotificationType.WARNING -> android.R.drawable.ic_dialog_alert
                NotificationType.ERROR -> android.R.drawable.ic_dialog_alert
            }
            icon.setImageResource(iconRes)
            
            title.text = notification.title
            message.text = notification.message
            time.text = formatTime(notification.time)
            
            // Визуальное отображение прочитанности уведомления
            if (notification.isRead) {
                itemView.alpha = 0.6f
            } else {
                itemView.alpha = 1.0f
            }
        }
        
        // Форматирование времени уведомления
        private fun formatTime(date: Date): String {
            val now = Date()
            val diff = now.time - date.time
            val minutes = diff / (1000 * 60)
            val hours = diff / (1000 * 60 * 60)
            val days = diff / (1000 * 60 * 60 * 24)
            
            return when {
                minutes < 1 -> "Только что"
                minutes < 60 -> "$minutes ${getMinutesText(minutes.toInt())} назад"
                hours < 24 -> "$hours ${getHoursText(hours.toInt())} назад"
                days < 7 -> "$days ${getDaysText(days.toInt())} назад"
                else -> {
                    val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale("ru", "RU"))
                    dateFormat.format(date)
                }
            }
        }
        
        private fun getMinutesText(minutes: Int): String {
            return when {
                minutes % 10 == 1 && minutes % 100 != 11 -> "минуту"
                minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "минуты"
                else -> "минут"
            }
        }
        
        private fun getHoursText(hours: Int): String {
            return when {
                hours % 10 == 1 && hours % 100 != 11 -> "час"
                hours % 10 in 2..4 && hours % 100 !in 12..14 -> "часа"
                else -> "часов"
            }
        }
        
        private fun getDaysText(days: Int): String {
            return when {
                days % 10 == 1 && days % 100 != 11 -> "день"
                days % 10 in 2..4 && days % 100 !in 12..14 -> "дня"
                else -> "дней"
            }
        }
    }
}


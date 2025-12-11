package com.nutritionhelper.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.nutritionhelper.databinding.FragmentNotificationsBinding
import com.nutritionhelper.ui.profile.data.NotificationData
import com.nutritionhelper.ui.profile.data.NotificationType
import java.util.Calendar
import java.util.Date

// Фрагмент для отображения уведомлений
class NotificationsFragment : Fragment() {
    private var _binding: FragmentNotificationsBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var adapter: NotificationsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews()
    }

    private fun setupViews() {
        binding.btnBack.setOnClickListener {
            activity?.supportFragmentManager?.popBackStack()
        }
        
        setupRecyclerView()
        loadNotifications()
    }
    
    // Настройка RecyclerView
    private fun setupRecyclerView() {
        adapter = NotificationsAdapter(emptyList()) { notification ->
            onNotificationClick(notification)
        }
        
        binding.rvNotifications.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotifications.adapter = adapter
    }
    
    // Обработчик клика на уведомление
    private fun onNotificationClick(notification: NotificationData) {
        // TODO: Реализовать открытие детальной информации уведомления
        // navigateToNotificationDetails(notification)
        
        // Пометка уведомления как прочитанного
        if (!notification.isRead) {
            com.nutritionhelper.ui.profile.data.NotificationsManager.markAsRead(notification.id)
            // Обновляем список для отображения изменений
            updateNotificationsList(com.nutritionhelper.ui.profile.data.NotificationsManager.getAllNotifications())
        }
    }
    
    // Метод для загрузки уведомлений
    private fun loadNotifications() {
        // TODO: Реализовать загрузку уведомлений из API
        // Пример:
        // CoroutineScope(Dispatchers.Main).launch {
        //     withContext(Dispatchers.IO) {
        //         com.nutritionhelper.ui.profile.data.NotificationsManager.loadNotificationsFromApi()
        //     }
        //     val notifications = com.nutritionhelper.ui.profile.data.NotificationsManager.getAllNotifications()
        //     updateNotificationsList(notifications)
        // }
        
        // Загрузка уведомлений из менеджера (заглушка)
        com.nutritionhelper.ui.profile.data.NotificationsManager.initialize()
        val notifications = com.nutritionhelper.ui.profile.data.NotificationsManager.getAllNotifications()
        updateNotificationsList(notifications)
    }
    
    // Обновление списка уведомлений
    private fun updateNotificationsList(notifications: List<NotificationData>) {
        adapter = NotificationsAdapter(notifications) { notification ->
            onNotificationClick(notification)
        }
        binding.rvNotifications.adapter = adapter
        adapter.notifyDataSetChanged()
        
        // Показ/скрытие пустого состояния
        if (notifications.isEmpty()) {
            binding.llEmptyState.visibility = View.VISIBLE
            binding.rvNotifications.visibility = View.GONE
        } else {
            binding.llEmptyState.visibility = View.GONE
            binding.rvNotifications.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


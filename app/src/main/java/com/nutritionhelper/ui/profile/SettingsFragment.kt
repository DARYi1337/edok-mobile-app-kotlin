package com.nutritionhelper.ui.profile

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nutritionhelper.R
import com.nutritionhelper.databinding.DialogLogoutConfirmationBinding
import com.nutritionhelper.databinding.FragmentSettingsBinding
import com.nutritionhelper.ui.auth.LoginActivity
import com.nutritionhelper.ui.auth.data.AuthServiceImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Фрагмент для отображения настроек
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    
    // Сервис для работы с авторизацией
    private val authService = AuthServiceImpl()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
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
        
        setupSettingsItems()
        
        binding.btnLogout.setOnClickListener {
            animateButtonClick(binding.btnLogout) {
                showLogoutConfirmationDialog()
            }
        }
    }
    
    // Настройка обработчиков для плашек настроек
    private fun setupSettingsItems() {
        // Настройка языка
        binding.llLanguage.setOnClickListener {
            // TODO: Реализовать открытие выбора языка
            Toast.makeText(requireContext(), "Выбор языка (заглушка)", Toast.LENGTH_SHORT).show()
        }
        
        // Настройка уведомлений
        binding.llNotifications.setOnClickListener {
            // TODO: Реализовать открытие настроек уведомлений
            Toast.makeText(requireContext(), "Настройки уведомлений (заглушка)", Toast.LENGTH_SHORT).show()
        }
        
        // Настройка приватности
        binding.llPrivacy.setOnClickListener {
            // TODO: Реализовать открытие настроек приватности
            Toast.makeText(requireContext(), "Настройки приватности (заглушка)", Toast.LENGTH_SHORT).show()
        }
        
        // О приложении
        binding.llAbout.setOnClickListener {
            // TODO: Реализовать открытие информации о приложении
            Toast.makeText(requireContext(), "О приложении (заглушка)", Toast.LENGTH_SHORT).show()
        }
    }
    
    // Показ диалога подтверждения выхода
    private fun showLogoutConfirmationDialog() {
        val context = context ?: return
        if (!isAdded) return
        
        val dialogBinding = DialogLogoutConfirmationBinding.inflate(layoutInflater)
        
        val dialog = AlertDialog.Builder(context, R.style.CustomAlertDialog)
            .setView(dialogBinding.root)
            .setCancelable(true)
            .create()
        
        // Настройка прозрачного фона для диалога
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        
        // Находим корневой контейнер диалога для анимации
        val dialogView = dialogBinding.root
        
        // Анимация появления диалога
        dialogView.alpha = 0f
        dialogView.scaleX = 0.8f
        dialogView.scaleY = 0.8f
        
        dialog.show()
        
        // Анимация появления
        dialogView.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(300)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
        
        // Обработчик кнопки "Отмена"
        dialogBinding.btnCancel.setOnClickListener {
            animateButtonClick(dialogBinding.btnCancel) {
                // Анимация закрытия диалога
                dialogView.animate()
                    .alpha(0f)
                    .scaleX(0.8f)
                    .scaleY(0.8f)
                    .setDuration(200)
                    .setInterpolator(android.view.animation.AccelerateInterpolator())
                    .withEndAction {
                        dialog.dismiss()
                    }
                    .start()
            }
        }
        
        // Обработчик кнопки "Выйти"
        dialogBinding.btnLogoutConfirm.setOnClickListener {
            animateButtonClick(dialogBinding.btnLogoutConfirm) {
                // Анимация закрытия диалога
                dialogView.animate()
                    .alpha(0f)
                    .scaleX(0.8f)
                    .scaleY(0.8f)
                    .setDuration(200)
                    .setInterpolator(android.view.animation.AccelerateInterpolator())
                    .withEndAction {
                        dialog.dismiss()
                        performLogout()
                    }
                    .start()
            }
        }
    }
    
    // Выполнение выхода из аккаунта
    private fun performLogout() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                // Проверяем, что view еще существует
                if (_binding == null) return@launch
                
                // Показываем индикатор загрузки (можно добавить ProgressBar)
                binding.btnLogout.isEnabled = false
                
                // Выполняем выход через WebAPI
                val result = withContext(Dispatchers.IO) {
                    authService.logout()
                }
                
                // Проверяем, что view еще существует после выполнения корутины
                if (_binding == null) return@launch
                
                // Обрабатываем результат
                result.getOrNull()?.let {
                    // Успешный выход
                    // Переход на экран входа
                    navigateToLogin()
                } ?: run {
                    // Ошибка при выходе
                    val exception = result.exceptionOrNull()
                    Toast.makeText(
                        requireContext(),
                        "Ошибка при выходе: ${exception?.message ?: "Неизвестная ошибка"}",
                        Toast.LENGTH_LONG
                    ).show()
                    
                    // Восстанавливаем кнопку
                    binding.btnLogout.isEnabled = true
                }
            } catch (e: Exception) {
                // Проверяем, что view еще существует
                if (_binding == null) return@launch
                
                // Обработка неожиданных ошибок
                Toast.makeText(
                    requireContext(),
                    "Произошла ошибка: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
                
                // Восстанавливаем кнопку
                binding.btnLogout.isEnabled = true
            }
        }
    }
    
    // Переход на экран авторизации
    private fun navigateToLogin() {
        val context = context ?: return
        if (!isAdded) return
        
        val intent = Intent(context, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        activity?.finish()
    }
    
    // Анимация нажатия на кнопку
    private fun animateButtonClick(button: View, action: () -> Unit) {
        val scaleX = ObjectAnimator.ofFloat(button, "scaleX", 1f, 0.95f, 1f)
        val scaleY = ObjectAnimator.ofFloat(button, "scaleY", 1f, 0.95f, 1f)
        
        scaleX.duration = 150
        scaleY.duration = 150
        
        scaleX.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                action()
            }
        })
        
        scaleX.start()
        scaleY.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


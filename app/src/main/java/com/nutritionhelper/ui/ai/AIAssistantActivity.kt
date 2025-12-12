package com.nutritionhelper.ui.ai

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.R
import com.nutritionhelper.databinding.ActivityAiAssistantBinding
import com.nutritionhelper.ui.camera.CameraActivity

class AIAssistantActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAiAssistantBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiAssistantBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        setupAnimations()
        setupBottomNavigation()
    }
    
    private fun setupBottomNavigation() {
        // Кнопка "Главная" - возврат на главный экран
        binding.llHome.setOnClickListener {
            val intent = Intent(this, com.nutritionhelper.ui.main.MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
        
        // Кнопка камеры
        binding.fabCamera.setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
        }
        
        // Кнопка "AI помощник" - уже на этой странице, ничего не делаем
    }

    private fun setupViews() {
        // Кнопки быстрых действий
        binding.btnCalories.setOnClickListener {
            openChatWithMessage(getString(R.string.calories_quick))
        }

        binding.btnDocuments.setOnClickListener {
            openChatWithMessage(getString(R.string.documents_quick))
        }

        binding.btnSport.setOnClickListener {
            openChatWithMessage(getString(R.string.sport_quick))
        }

        // Кнопка нового чата
        binding.btnNewChat.setOnClickListener {
            val inputText = binding.etInput.text?.toString()?.trim()
            if (!inputText.isNullOrEmpty()) {
                openChatWithMessage(inputText)
            } else {
                openChatWithMessage("")
            }
        }

        // Поле ввода - отправка по Enter
        binding.etInput.setOnEditorActionListener { _, _, _ ->
            val inputText = binding.etInput.text?.toString()?.trim()
            if (!inputText.isNullOrEmpty()) {
                openChatWithMessage(inputText)
            }
            true
        }

        // Кнопки генерации
        binding.btnGenerateWorkout.setOnClickListener {
            openChatWithMessage(getString(R.string.workout_description))
        }

        binding.btnGenerateDiet.setOnClickListener {
            openChatWithMessage(getString(R.string.diet_generation_description))
        }

        // Иконка галереи в поле ввода
        binding.tilInput.setEndIconOnClickListener {
            // TODO: Реализовать выбор изображения
        }
        
        // Кнопка профиля (аватар)
        binding.ivAvatar.setOnClickListener {
            openProfile()
        }
    }
    
    private fun openProfile() {
        // Открываем профиль через MainActivity
        val intent = Intent(this, com.nutritionhelper.ui.main.MainActivity::class.java)
        intent.putExtra("open_profile", true)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }

    private fun setupAnimations() {
        // Анимация появления элементов
        binding.llHeader.alpha = 0f
        binding.llHeader.animate()
            .alpha(1f)
            .setDuration(300)
            .start()

        binding.cardAppIcon.alpha = 0f
        binding.cardAppIcon.scaleX = 0.8f
        binding.cardAppIcon.scaleY = 0.8f
        binding.cardAppIcon.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(400)
            .setStartDelay(100)
            .start()

        binding.tvQuestion.alpha = 0f
        binding.tvQuestion.translationY = 20f
        binding.tvQuestion.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(200)
            .start()

        binding.tilInput.alpha = 0f
        binding.tilInput.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(300)
            .start()

        binding.llQuickActions.alpha = 0f
        binding.llQuickActions.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(400)
            .start()

        binding.btnNewChat.alpha = 0f
        binding.btnNewChat.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(500)
            .start()

        binding.llAutomationHeader.alpha = 0f
        binding.llAutomationHeader.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(600)
            .start()

        binding.llAutomationCards.alpha = 0f
        binding.llAutomationCards.translationY = 30f
        binding.llAutomationCards.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .setStartDelay(700)
            .start()
    }

    private fun openChatWithMessage(message: String) {
        val intent = Intent(this, AIChatActivity::class.java)
        if (message.isNotEmpty()) {
            intent.putExtra("initial_message", message)
        }
        startActivity(intent)
    }
}

package com.nutritionhelper.ui.ai

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.nutritionhelper.databinding.ActivityAiChatBinding
import com.nutritionhelper.ui.ai.data.ChatMessage
import java.util.UUID

class AIChatActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAiChatBinding
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter
    private val handler = Handler(Looper.getMainLooper())
    private var isLoadingResponse = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupInputField()
        setupSuggestionButtons()
        setupOptionCards()
        setupToolbar()

        // Получаем начальное сообщение из Intent, если есть
        val initialMessage = intent.getStringExtra("initial_message")
        if (!initialMessage.isNullOrEmpty()) {
            addUserMessage(initialMessage)
            simulateAIResponse(initialMessage)
        }
    }

    private fun setupToolbar() {
        // Настройка кнопки назад в toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        adapter = ChatAdapter(messages)
        binding.rvChatMessages.layoutManager = LinearLayoutManager(this).apply {
            stackFromEnd = true
        }
        binding.rvChatMessages.adapter = adapter
    }

    private fun setupInputField() {
        // Обработка изменения текста
        binding.etMessage.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                // Можно добавить логику для активации/деактивации кнопки отправки
                val hasText = !s.isNullOrEmpty() && s.toString().trim().isNotEmpty()
                // Здесь можно изменить видимость кнопки отправки, если она есть
            }
        })

        // Отправка по Enter
        binding.etMessage.setOnEditorActionListener { _, _, _ ->
            if (!isLoadingResponse) {
                sendMessage()
            }
            true
        }

        // Кнопка добавления вложений
        binding.btnAdd.setOnClickListener {
            if (!isLoadingResponse) {
                showAttachmentOptions()
            }
        }

        // Кнопка голосового ввода
        binding.btnMicrophone.setOnClickListener {
            if (!isLoadingResponse) {
                startVoiceInput()
            }
        }
    }

    private fun setupSuggestionButtons() {
        binding.btnSuggestion1.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.btnSuggestion1.text.toString()
                sendSuggestionMessage(message)
            }
        }

        binding.btnSuggestion2.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.btnSuggestion2.text.toString()
                sendSuggestionMessage(message)
            }
        }

        binding.btnSuggestion3.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.btnSuggestion3.text.toString()
                sendSuggestionMessage(message)
            }
        }

        binding.btnSuggestion4.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.btnSuggestion4.text.toString()
                sendSuggestionMessage(message)
            }
        }

        binding.btnSuggestion5.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.btnSuggestion5.text.toString()
                sendSuggestionMessage(message)
            }
        }
    }

    private fun setupOptionCards() {
        // Карточка варианта 1: Программа тренировок
        binding.cardOption1.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.tvOption1.text.toString()
                sendSuggestionMessage(message)
            }
        }

        // Карточка варианта 2: Подборка продуктов
        binding.cardOption2.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.tvOption2.text.toString()
                sendSuggestionMessage(message)
            }
        }

        // Карточка варианта 3: Запрещенные продукты
        binding.cardOption3.setOnClickListener {
            if (!isLoadingResponse) {
                val message = binding.tvOption3.text.toString()
                sendSuggestionMessage(message)
            }
        }
    }

    private fun sendSuggestionMessage(message: String) {
        // Скрываем варианты после выбора
        hideOptionsSection()
        addUserMessage(message)
        simulateAIResponse(message)
    }

    private fun sendMessage() {
        val messageText = binding.etMessage.text?.toString()?.trim()
        if (!messageText.isNullOrEmpty() && !isLoadingResponse) {
            addUserMessage(messageText)
            binding.etMessage.text?.clear()
            hideOptionsSection()
            simulateAIResponse(messageText)
        }
    }

    private fun hideOptionsSection() {
        // Скрываем секцию с вариантами после отправки сообщения
        binding.tvOptionsTitle.visibility = View.GONE
        binding.llOptionsCards.visibility = View.GONE
    }

    private fun addUserMessage(text: String) {
        val message = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = text,
            isFromUser = true
        )
        messages.add(message)
        adapter.notifyItemInserted(messages.size - 1)
        scrollToBottom()
    }

    private fun addAIMessage(text: String) {
        val message = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = text,
            isFromUser = false
        )
        messages.add(message)
        adapter.notifyItemInserted(messages.size - 1)
        scrollToBottom()
    }

    private fun scrollToBottom() {
        if (messages.isNotEmpty()) {
            binding.rvChatMessages.post {
                binding.rvChatMessages.smoothScrollToPosition(messages.size - 1)
            }
        }
    }

    private fun simulateAIResponse(userMessage: String) {
        if (isLoadingResponse) return
        
        isLoadingResponse = true
        blockAllButtons(true) // Блокируем все кнопки
        showTypingIndicator()

        // Симулируем задержку ответа ИИ (1-3 секунды)
        val delay = (1000..3000).random().toLong()
        
        handler.postDelayed({
            hideTypingIndicator()
            
            val response = generateAIResponse(userMessage)
            addAIMessage(response)
            
            isLoadingResponse = false
            blockAllButtons(false) // Разблокируем все кнопки
        }, delay)
    }
    
    // Блокировка/разблокировка всех кнопок во время ожидания ответа ИИ
    private fun blockAllButtons(block: Boolean) {
        // Блокируем кнопки подсказок
        binding.btnSuggestion1.isEnabled = !block
        binding.btnSuggestion2.isEnabled = !block
        binding.btnSuggestion3.isEnabled = !block
        binding.btnSuggestion4.isEnabled = !block
        binding.btnSuggestion5.isEnabled = !block
        
        // Блокируем карточки вариантов (используем isClickable для CardView)
        binding.cardOption1.isClickable = !block
        binding.cardOption1.isFocusable = !block
        binding.cardOption2.isClickable = !block
        binding.cardOption2.isFocusable = !block
        binding.cardOption3.isClickable = !block
        binding.cardOption3.isFocusable = !block
        
        // Блокируем поле ввода
        binding.etMessage.isEnabled = !block
        
        // Блокируем кнопки действий
        binding.btnAdd.isEnabled = !block
        binding.btnMicrophone.isEnabled = !block
        
        // Визуальная индикация блокировки
        val alpha = if (block) 0.5f else 1.0f
        binding.btnSuggestion1.alpha = alpha
        binding.btnSuggestion2.alpha = alpha
        binding.btnSuggestion3.alpha = alpha
        binding.btnSuggestion4.alpha = alpha
        binding.btnSuggestion5.alpha = alpha
        binding.cardOption1.alpha = alpha
        binding.cardOption2.alpha = alpha
        binding.cardOption3.alpha = alpha
        binding.etMessage.alpha = alpha
        binding.btnAdd.alpha = alpha
        binding.btnMicrophone.alpha = alpha
    }

    private fun showTypingIndicator() {
        // Добавляем индикатор печати (можно добавить специальный тип сообщения)
        val typingMessage = ChatMessage(
            id = "typing_${System.currentTimeMillis()}",
            text = "ИИ печатает...",
            isFromUser = false
        )
        messages.add(typingMessage)
        adapter.notifyItemInserted(messages.size - 1)
        scrollToBottom()
    }

    private fun hideTypingIndicator() {
        // Удаляем индикатор печати
        val typingIndex = messages.indexOfFirst { it.id.startsWith("typing_") }
        if (typingIndex != -1) {
            messages.removeAt(typingIndex)
            adapter.notifyItemRemoved(typingIndex)
        }
    }

    private fun generateAIResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        
        return when {
            // Тренировки и спорт
            lowerMessage.contains("тренировк") || 
            lowerMessage.contains("спорт") || 
            lowerMessage.contains("упражнен") ||
            lowerMessage.contains("фитнес") -> {
                """Отлично! Составлю для вас персональную программу тренировок.

📋 Программа будет включать:
• Разминку (5-10 минут)
• Основной блок упражнений (30-40 минут)
• Заминку и растяжку (5-10 минут)

💪 Рекомендации:
- Тренировки 3-4 раза в неделю
- Чередование силовых и кардио нагрузок
- Постепенное увеличение интенсивности

Учитывая ваши параметры, рекомендую начать с базовых упражнений и постепенно увеличивать нагрузку. Хотите получить детальный план на неделю?"""
            }
            
            // Рацион и диета
            lowerMessage.contains("рацион") || 
            lowerMessage.contains("диет") || 
            lowerMessage.contains("питани") ||
            lowerMessage.contains("меню") -> {
                """Помогу составить персональный рацион питания! 🍎

📊 Основываясь на ваших параметрах:
• Рост: учитывается
• Вес: учитывается  
• Цель: учитывается
• Активность: учитывается

🍽️ Рекомендации по питанию:
- Завтрак: богат белком и сложными углеводами
- Обед: сбалансированный, с овощами
- Ужин: легкий, преимущественно белок
- Перекусы: орехи, фрукты, йогурт

📈 Калорийность: рассчитана под вашу цель
⚖️ БЖУ: сбалансировано для оптимального результата

Хотите получить детальное меню на неделю с рецептами?"""
            }
            
            // Продукты и предпочтения
            lowerMessage.contains("продукт") || 
            lowerMessage.contains("подборк") ||
            lowerMessage.contains("предпочтени") -> {
                """Учитывая ваши предпочтения и цели, рекомендую следующие продукты:

✅ Рекомендуемые:
• Белковые: курица, рыба, яйца, творог, бобовые
• Углеводы: овсянка, гречка, бурый рис, цельнозерновой хлеб
• Жиры: авокадо, орехи, оливковое масло, рыба
• Овощи: все виды, особенно зеленые листовые
• Фрукты: ягоды, яблоки, цитрусовые

❌ Ограничить:
• Сладости и выпечку
• Фастфуд
• Газированные напитки
• Алкоголь

💡 Совет: делайте акцент на натуральных продуктах и готовьте дома. Это поможет контролировать состав и калорийность блюд."""
            }
            
            // Запрещенные продукты
            lowerMessage.contains("нельзя") || 
            lowerMessage.contains("запрещен") ||
            lowerMessage.contains("исключит") -> {
                """Исходя из ваших параметров и целей, рекомендую ограничить или исключить:

🚫 Полностью исключить:
• Трансжиры (маргарин, фастфуд)
• Сладкие газированные напитки
• Алкоголь (особенно при похудении)
• Полуфабрикаты с большим количеством добавок

⚠️ Ограничить:
• Сладости и кондитерские изделия
• Белый хлеб и выпечку
• Жареные блюда
• Колбасы и копчености
• Соль (не более 5г в день)

✅ Альтернативы:
• Вместо сладкого - фрукты и ягоды
• Вместо белого хлеба - цельнозерновой
• Вместо жареного - запеченное или на пару
• Вместо колбасы - натуральное мясо

Помните: важно не только исключить вредное, но и добавить полезное!"""
            }
            
            // Калории
            lowerMessage.contains("калори") || 
            lowerMessage.contains("ккал") -> {
                """Помогу с расчетом калорий! 📊

Ваша суточная норма калорий рассчитывается на основе:
• Базового метаболизма (BMR)
• Уровня активности
• Вашей цели (похудение/набор/поддержание)

📈 Рекомендации:
- Для похудения: дефицит 300-500 ккал
- Для набора: профицит 300-500 ккал  
- Для поддержания: баланс калорий

🍎 Распределение БЖУ:
• Белки: 25-30% от калорий
• Углеводы: 40-50% от калорий
• Жиры: 20-30% от калорий

Хотите получить детальный расчет с учетом ваших параметров?"""
            }
            
            // Документы и аналитика
            lowerMessage.contains("документ") || 
            lowerMessage.contains("аналитик") ||
            lowerMessage.contains("отчет") -> {
                """Могу помочь с документами и аналитикой! 📄

Доступные функции:
• Отчеты по питанию за период
• Графики прогресса
• Экспорт данных
• Сравнение периодов

📊 Что могу предоставить:
- Дневной/недельный/месячный отчет
- Анализ БЖУ и калорий
- График изменений веса
- Статистику по продуктам

Хотите получить конкретный отчет? Укажите период и тип данных."""
            }
            
            // Приветствие и общие вопросы
            lowerMessage.contains("привет") || 
            lowerMessage.contains("здравствуй") ||
            lowerMessage.contains("помощь") ||
            lowerMessage.contains("что ты умеешь") -> {
                """Привет! Я ваш персональный помощник по питанию и тренировкам! 👋

Я могу помочь вам с:
🍎 Составлением персонального рациона питания
💪 Созданием программы тренировок
📊 Расчетом калорий и БЖУ
📈 Аналитикой вашего прогресса
🍽️ Подбором продуктов по вашим предпочтениям
📄 Подготовкой отчетов и документов

Просто задайте вопрос или выберите один из вариантов выше! Что вас интересует?"""
            }
            
            // По умолчанию
            else -> {
                """Понял ваш запрос! Обрабатываю информацию и подготовлю для вас персональные рекомендации.

Могу помочь с:
• Планированием питания
• Программой тренировок
• Расчетом калорий
• Аналитикой прогресса
• Ответами на вопросы о здоровье

Уточните, пожалуйста, что именно вас интересует, и я дам более детальный ответ! 💡"""
            }
        }
    }

    private fun showAttachmentOptions() {
        // Заглушка для выбора вложений
        Toast.makeText(
            this,
            "Выбор вложений:\n• Фото блюда\n• Документ\n• Сканирование",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun startVoiceInput() {
        // Заглушка для голосового ввода
        Toast.makeText(
            this,
            "Голосовой ввод активирован. Говорите...",
            Toast.LENGTH_SHORT
        ).show()
        
        // Симуляция голосового ввода через 2 секунды
        handler.postDelayed({
            val simulatedVoiceText = "Составь мне рацион на завтрак"
            binding.etMessage.setText(simulatedVoiceText)
            Toast.makeText(
                this,
                "Распознано: $simulatedVoiceText",
                Toast.LENGTH_SHORT
            ).show()
        }, 2000)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}

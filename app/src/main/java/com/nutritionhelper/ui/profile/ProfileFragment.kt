package com.nutritionhelper.ui.profile

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nutritionhelper.R
import com.nutritionhelper.databinding.FragmentProfileBinding
import com.nutritionhelper.ui.profile.data.ProfileApiServiceImpl
import com.nutritionhelper.ui.profile.data.ProfileData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    // Сервис для работы с WebAPI
    private val profileApiService = ProfileApiServiceImpl()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews()
        initializeNotifications()
        
        if (savedInstanceState == null) {
            animateViewsOnLoad()
        }
    }
    
    override fun onResume() {
        super.onResume()
        updateNotificationBadge()
    }

    private fun setupViews() {
        binding.btnNotifications.setOnClickListener {
            openNotificationsScreen()
        }
        
        binding.ivSettings.setOnClickListener {
            openSettingsScreen()
        }
        
        binding.ivEditAvatar.setOnClickListener {
            // TODO: Реализовать выбор/изменение фото профиля
            // Пример: 
            // val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            // startActivityForResult(intent, REQUEST_CODE_PICK_IMAGE)
        }
        
        binding.btnConfirm.setOnClickListener {
            animateButtonClick(binding.btnConfirm) {
                saveProfileAndReturnHome()
            }
        }
        
        // Обработчики для полей с диалогами - клик на все поле
        setupFieldClickHandlers()
        
        setupHeightWeightValidation()
        
        // Фиксируем цвет границ для всех полей (черная обводка всегда)
        fixNonEditableFieldColors()
    }
    
    
    // Фиксация цвета границ для всех полей (черная обводка всегда)
    private fun fixNonEditableFieldColors() {
        val context = context ?: return
        val darkGreyColor = ContextCompat.getColor(context, R.color.dark_grey)
        val whiteColor = ContextCompat.getColor(context, R.color.white)
        
        // Убеждаемся, что фон всегда белый для всех полей
        binding.tilHeight.boxBackgroundColor = whiteColor
        binding.tilWeight.boxBackgroundColor = whiteColor
        binding.tilBirthDate.boxBackgroundColor = whiteColor
        binding.tilGender.boxBackgroundColor = whiteColor
        binding.tilGoal.boxBackgroundColor = whiteColor
        
        // Устанавливаем черную обводку для всех полей
        binding.tilHeight.boxStrokeColor = darkGreyColor
        binding.tilHeight.boxStrokeWidth = 1
        binding.tilWeight.boxStrokeColor = darkGreyColor
        binding.tilWeight.boxStrokeWidth = 1
        binding.tilBirthDate.boxStrokeColor = darkGreyColor
        binding.tilBirthDate.boxStrokeWidth = 1
        binding.tilGender.boxStrokeColor = darkGreyColor
        binding.tilGender.boxStrokeWidth = 1
        binding.tilGoal.boxStrokeColor = darkGreyColor
        binding.tilGoal.boxStrokeWidth = 1
        
        // Запускаем периодическую проверку и установку цвета для всех полей
        colorFixHandler = android.os.Handler(android.os.Looper.getMainLooper())
        colorFixHandler?.post(colorFixRunnable)
        
        // Переопределяем обработчики кликов
        binding.etBirthDate.setOnClickListener {
            showDatePicker()
            // Принудительно устанавливаем цвет после клика
            binding.tilBirthDate.post {
                binding.tilBirthDate.boxStrokeColor = darkGreyColor
                binding.tilBirthDate.boxStrokeWidth = 1
            }
        }
        
        binding.etGender.setOnClickListener {
            showGenderDialog()
            binding.tilGender.post {
                binding.tilGender.boxStrokeColor = darkGreyColor
                binding.tilGender.boxStrokeWidth = 1
            }
        }
        
        binding.etGoal.setOnClickListener {
            showGoalDialog()
            binding.tilGoal.post {
                binding.tilGoal.boxStrokeColor = darkGreyColor
                binding.tilGoal.boxStrokeWidth = 1
            }
        }
        
        // Переопределяем обработчики иконок
        binding.tilBirthDate.setEndIconOnClickListener {
            showDatePicker()
            binding.tilBirthDate.post {
                binding.tilBirthDate.boxStrokeColor = darkGreyColor
                binding.tilBirthDate.boxStrokeWidth = 1
            }
        }
        
        binding.tilGender.setEndIconOnClickListener {
            showGenderDialog()
            binding.tilGender.post {
                binding.tilGender.boxStrokeColor = darkGreyColor
                binding.tilGender.boxStrokeWidth = 1
            }
        }
        
        binding.tilGoal.setEndIconOnClickListener {
            showGoalDialog()
            binding.tilGoal.post {
                binding.tilGoal.boxStrokeColor = darkGreyColor
                binding.tilGoal.boxStrokeWidth = 1
            }
        }
    }
    
    private var colorFixHandler: android.os.Handler? = null
    private val colorFixRunnable = object : Runnable {
        override fun run() {
            if (!isAdded || _binding == null) return
            val context = context ?: return
            val darkGreyColor = ContextCompat.getColor(context, R.color.dark_grey)
            val whiteColor = ContextCompat.getColor(context, R.color.white)
            
            // Принудительно устанавливаем черную обводку для всех полей
            binding.tilHeight.boxStrokeColor = darkGreyColor
            binding.tilHeight.boxStrokeWidth = 1
            binding.tilWeight.boxStrokeColor = darkGreyColor
            binding.tilWeight.boxStrokeWidth = 1
            binding.tilBirthDate.boxStrokeColor = darkGreyColor
            binding.tilBirthDate.boxStrokeWidth = 1
            binding.tilGender.boxStrokeColor = darkGreyColor
            binding.tilGender.boxStrokeWidth = 1
            binding.tilGoal.boxStrokeColor = darkGreyColor
            binding.tilGoal.boxStrokeWidth = 1
            
            // Убеждаемся, что фон всегда белый для всех полей
            binding.tilHeight.boxBackgroundColor = whiteColor
            binding.tilWeight.boxBackgroundColor = whiteColor
            binding.tilBirthDate.boxBackgroundColor = whiteColor
            binding.tilGender.boxBackgroundColor = whiteColor
            binding.tilGoal.boxBackgroundColor = whiteColor
            
            // Продолжаем проверку каждые 50мс
            colorFixHandler?.postDelayed(this, 50)
        }
    }
    
    // Настройка обработчиков кликов для полей с диалогами
    private fun setupFieldClickHandlers() {
        // Поле даты рождения - клик на все поле
        binding.etBirthDate.setOnClickListener {
            showDatePicker()
        }
        
        binding.tilBirthDate.setEndIconOnClickListener {
            showDatePicker()
        }
        
        // Поле пола - клик на все поле
        binding.etGender.setOnClickListener {
            showGenderDialog()
        }
        
        binding.tilGender.setEndIconOnClickListener {
            showGenderDialog()
        }
        
        // Поле цели - клик на все поле
        binding.etGoal.setOnClickListener {
            showGoalDialog()
        }
        
        binding.tilGoal.setEndIconOnClickListener {
            showGoalDialog()
        }
    }
    
    
    // Инициализация уведомлений и установка callback для обновления счетчика
    private fun initializeNotifications() {
        // Инициализируем менеджер уведомлений
        com.nutritionhelper.ui.profile.data.NotificationsManager.initialize()
        
        // Устанавливаем callback для обновления счетчика при изменении непрочитанных уведомлений
        com.nutritionhelper.ui.profile.data.NotificationsManager.setOnUnreadCountChangedListener { count ->
            updateNotificationBadge(count)
        }
        
        // Обновляем счетчик при загрузке
        updateNotificationBadge()
    }
    
    // Обновление счетчика непрочитанных уведомлений
    private fun updateNotificationBadge(count: Int? = null) {
        val unreadCount = count ?: com.nutritionhelper.ui.profile.data.NotificationsManager.getUnreadCount()
        
        if (unreadCount > 0) {
            binding.tvNotificationBadge.text = unreadCount.toString()
            binding.tvNotificationBadge.visibility = View.VISIBLE
        } else {
            binding.tvNotificationBadge.visibility = View.GONE
        }
    }
    
    // Открытие экрана уведомлений
    private fun openNotificationsScreen() {
        (activity as? com.nutritionhelper.ui.main.MainActivity)?.loadNotificationsFragment()
    }
    
    // Открытие экрана настроек
    private fun openSettingsScreen() {
        (activity as? com.nutritionhelper.ui.main.MainActivity)?.loadSettingsFragment()
    }
    
    // Показ диалога выбора пола
    private fun showGenderDialog() {
        val context = context ?: return
        if (!isAdded) return
        
        val genderOptions = arrayOf(
            getString(R.string.male),
            getString(R.string.female)
        )
        
        val builder = android.app.AlertDialog.Builder(context)
        builder.setTitle(getString(R.string.gender))
        builder.setItems(genderOptions) { _, which ->
            if (!isAdded || _binding == null) return@setItems
            // Устанавливаем выбранное значение в поле
            binding.etGender.setText(genderOptions[which])
        }
        builder.show()
    }
    
    // Показ диалога выбора цели использования трекера
    private fun showGoalDialog() {
        val context = context ?: return
        if (!isAdded) return
        
        val goalOptions = arrayOf(
            getString(R.string.goal_surplus),
            getString(R.string.goal_deficit),
            getString(R.string.goal_maintenance)
        )
        
        val builder = android.app.AlertDialog.Builder(context)
        builder.setTitle(getString(R.string.select_goal))
        builder.setItems(goalOptions) { _, which ->
            if (!isAdded || _binding == null) return@setItems
            // Устанавливаем выбранное значение в поле
            binding.etGoal.setText(goalOptions[which])
        }
        builder.show()
    }
    
    // Показ DatePicker для выбора даты рождения с русской локалью
    private fun showDatePicker() {
        val context = context ?: return
        if (!isAdded) return
        
        val calendar = Calendar.getInstance(Locale("ru", "RU"))
        
        // Парсим текущую дату из поля, если она есть
        val currentDateText = binding.etBirthDate.text?.toString()
        if (!currentDateText.isNullOrEmpty()) {
            try {
                val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale("ru", "RU"))
                val date = dateFormat.parse(currentDateText)
                if (date != null) {
                    calendar.time = date
                }
            } catch (e: Exception) {
                // Если не удалось распарсить, используем текущую дату
            }
        }
        
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        
        // Создание и показ DatePickerDialog с русской локалью
        val datePickerDialog = DatePickerDialog(
            context,
            { _, selectedYear, selectedMonth, selectedDay ->
                if (!isAdded || _binding == null) return@DatePickerDialog
                // Форматируем выбранную дату
                val selectedCalendar = Calendar.getInstance(Locale("ru", "RU"))
                selectedCalendar.set(selectedYear, selectedMonth, selectedDay)
                val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale("ru", "RU"))
                val formattedDate = dateFormat.format(selectedCalendar.time)
                
                // Устанавливаем дату в поле
                binding.etBirthDate.setText(formattedDate)
            },
            year,
            month,
            day
        )
        
        datePickerDialog.setTitle(getString(R.string.select_date))
        
        // Ограничение максимальной даты (нельзя выбрать будущую дату)
        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
        
        // Ограничение минимальной даты (100 лет назад)
        val minCalendar = Calendar.getInstance(Locale("ru", "RU"))
        minCalendar.add(Calendar.YEAR, -100)
        datePickerDialog.datePicker.minDate = minCalendar.timeInMillis
        
        // Попытка установить русскую локаль для календаря
        try {
            // Попытка установить русскую локаль для DatePicker
            val datePickerField = datePickerDialog.datePicker.javaClass.getDeclaredField("mCurrentLocale")
            datePickerField.isAccessible = true
            datePickerField.set(datePickerDialog.datePicker, Locale("ru", "RU"))
        } catch (e: Exception) {
            // Если не удалось, используем стандартный календарь
        }
        
        datePickerDialog.show()
    }
    
    // Валидация полей роста, веса и возраста с реалистичными ограничениями
    private fun setupHeightWeightValidation() {
        // Валидация роста: от 50 до 250 см
        binding.etHeight.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val height = s?.toString()?.toIntOrNull()
                if (height != null) {
                    when {
                        height < 50 -> binding.tilHeight.error = "Рост слишком мал (минимум 50 см)"
                        height > 250 -> binding.tilHeight.error = "Рост слишком велик (максимум 250 см)"
                        else -> binding.tilHeight.error = null
                    }
                } else {
                    binding.tilHeight.error = null
                }
            }
        })
        
        // Валидация веса: от 20 до 300 кг
        binding.etWeight.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val weight = s?.toString()?.toIntOrNull()
                if (weight != null) {
                    when {
                        weight < 20 -> binding.tilWeight.error = "Вес слишком мал (минимум 20 кг)"
                        weight > 300 -> binding.tilWeight.error = "Вес слишком велик (максимум 300 кг)"
                        else -> binding.tilWeight.error = null
                    }
                } else {
                    binding.tilWeight.error = null
                }
            }
        })
        
        // Валидация возраста через дату рождения
        binding.etBirthDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val dateString = s?.toString()
                if (!dateString.isNullOrEmpty()) {
                    validateAge(dateString)
                } else {
                    binding.tilBirthDate.error = null
                }
            }
        })
    }
    
    // Валидация возраста на основе даты рождения
    private fun validateAge(dateString: String) {
        try {
            val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            val birthDate = dateFormat.parse(dateString)
            
            if (birthDate != null) {
                val calendar = Calendar.getInstance()
                val currentYear = calendar.get(Calendar.YEAR)
                val currentMonth = calendar.get(Calendar.MONTH)
                val currentDay = calendar.get(Calendar.DAY_OF_MONTH)
                
                calendar.time = birthDate
                val birthYear = calendar.get(Calendar.YEAR)
                val birthMonth = calendar.get(Calendar.MONTH)
                val birthDay = calendar.get(Calendar.DAY_OF_MONTH)
                
                var age = currentYear - birthYear
                if (currentMonth < birthMonth || (currentMonth == birthMonth && currentDay < birthDay)) {
                    age--
                }
                
                when {
                    age < 0 -> binding.tilBirthDate.error = "Дата рождения не может быть в будущем"
                    age > 120 -> binding.tilBirthDate.error = "Возраст слишком велик (максимум 120 лет)"
                    age < 13 -> binding.tilBirthDate.error = "Минимальный возраст: 13 лет"
                    else -> binding.tilBirthDate.error = null
                }
            } else {
                binding.tilBirthDate.error = "Неверный формат даты"
            }
        } catch (e: Exception) {
            binding.tilBirthDate.error = "Неверный формат даты (дд.мм.гггг)"
        }
    }

    // Метод для сохранения профиля и возврата на главный экран
    private fun saveProfileAndReturnHome() {
        val height = binding.etHeight.text?.toString()?.toIntOrNull()
        val weight = binding.etWeight.text?.toString()?.toIntOrNull()
        
        // Парсинг даты рождения из строки в Date
        val birthDateString = binding.etBirthDate.text?.toString()
        val birthDate: Date? = birthDateString?.let { dateStr ->
            try {
                // Формат даты: dd.MM.yyyy (например, "13.12.2014")
                val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                dateFormat.parse(dateStr)
            } catch (e: Exception) {
                null
            }
        }
        
        // Конвертация пола из строки в Boolean (true = мужской, false = женский)
        val genderString = binding.etGender.text?.toString()
        val gender: Boolean? = genderString?.let { genderStr ->
            // Проверяем выбранное значение из диалога
            // true = мужской, false = женский
            when {
                genderStr == getString(R.string.male) -> true
                genderStr == getString(R.string.female) -> false
                else -> null
            }
        }
        
        // Валидация данных перед сохранением
        val heightValue = height
        val weightValue = weight
        
        if (heightValue != null && (heightValue < 50 || heightValue > 250)) {
            Toast.makeText(
                requireContext(),
                "Рост должен быть от 50 до 250 см",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        if (weightValue != null && (weightValue < 20 || weightValue > 300)) {
            Toast.makeText(
                requireContext(),
                "Вес должен быть от 20 до 300 кг",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        // Валидация даты рождения и возраста
        if (birthDate == null) {
            Toast.makeText(
                requireContext(),
                "Пожалуйста, укажите дату рождения",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        // Проверка возраста
        val calendar = Calendar.getInstance()
        val currentYear = calendar.get(Calendar.YEAR)
        val currentMonth = calendar.get(Calendar.MONTH)
        val currentDay = calendar.get(Calendar.DAY_OF_MONTH)
        
        calendar.time = birthDate
        val birthYear = calendar.get(Calendar.YEAR)
        val birthMonth = calendar.get(Calendar.MONTH)
        val birthDay = calendar.get(Calendar.DAY_OF_MONTH)
        
        var age = currentYear - birthYear
        if (currentMonth < birthMonth || (currentMonth == birthMonth && currentDay < birthDay)) {
            age--
        }
        
        if (age < 13) {
            Toast.makeText(
                requireContext(),
                "Минимальный возраст: 13 лет",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        if (age > 120) {
            Toast.makeText(
                requireContext(),
                "Возраст слишком велик (максимум 120 лет)",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        // Валидация пола
        if (gender == null) {
            Toast.makeText(
                requireContext(),
                "Пожалуйста, укажите пол",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        val goal = binding.etGoal.text?.toString()
        
        // Валидация цели
        if (goal.isNullOrEmpty()) {
            Toast.makeText(
                requireContext(),
                "Пожалуйста, выберите цель",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        
        // Создаем объект данных профиля
        val profileData = ProfileData(
            height = height,
            weight = weight,
            birthDate = birthDate,
            gender = gender,
            goal = goal
        )
        
        // Заглушка для сохранения с анимацией
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                // Проверяем, что view еще существует
                if (_binding == null) return@launch
                
                // Анимация нажатия кнопки
                val scaleX = ObjectAnimator.ofFloat(binding.btnConfirm, "scaleX", 1f, 0.95f, 1f)
                val scaleY = ObjectAnimator.ofFloat(binding.btnConfirm, "scaleY", 1f, 0.95f, 1f)
                scaleX.duration = 150
                scaleY.duration = 150
                scaleX.start()
                scaleY.start()
                
                // Показываем индикатор загрузки
                binding.btnConfirm.isEnabled = false
                binding.btnConfirm.text = "Сохранение..."
                binding.btnConfirm.alpha = 0.7f
                
                // Симулируем сохранение (заглушка)
                kotlinx.coroutines.delay(1500) // Задержка для демонстрации процесса
                
                // Проверяем, что view еще существует после задержки
                if (_binding == null) return@launch
                
                // Заглушка: всегда успешное сохранение
                // В реальном приложении здесь будет вызов API
                val result = withContext(Dispatchers.IO) {
                    // Симуляция сохранения
                    kotlinx.coroutines.delay(500)
                    Result.success(Unit)
                }
                
                // Проверяем, что view еще существует после выполнения корутины
                if (_binding == null) return@launch
                
                // Обрабатываем результат
                result.getOrNull()?.let {
                    // Успешное сохранение с анимацией
                    binding.btnConfirm.text = "Сохранено!"
                    binding.btnConfirm.alpha = 1f
                    
                    // Анимация успеха
                    val successScaleX = ObjectAnimator.ofFloat(binding.btnConfirm, "scaleX", 1f, 1.05f, 1f)
                    val successScaleY = ObjectAnimator.ofFloat(binding.btnConfirm, "scaleY", 1f, 1.05f, 1f)
                    successScaleX.duration = 300
                    successScaleY.duration = 300
                    successScaleX.start()
                    successScaleY.start()
                    
                    Toast.makeText(
                        requireContext(),
                        "Профиль успешно сохранен",
                        Toast.LENGTH_SHORT
                    ).show()
                    
                    // Возвращаемся на главный экран через 1 секунду
                    kotlinx.coroutines.delay(1000)
                    
                    if (_binding == null) return@launch
                    
                    activity?.let {
                        if (it is com.nutritionhelper.ui.main.MainActivity && isAdded) {
                            it.loadHomeFragment()
                        }
                    }
                } ?: run {
                    // Ошибка при сохранении
                    val exception = result.exceptionOrNull()
                    Toast.makeText(
                        requireContext(),
                        "Ошибка при сохранении: ${exception?.message ?: "Неизвестная ошибка"}",
                        Toast.LENGTH_LONG
                    ).show()
                    
                    // Восстанавливаем кнопку
                    binding.btnConfirm.isEnabled = true
                    binding.btnConfirm.text = "Подтвердить"
                    binding.btnConfirm.alpha = 1f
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
                
                binding.btnConfirm.isEnabled = true
                binding.btnConfirm.text = "Подтвердить"
                binding.btnConfirm.alpha = 1f
            }
        }
    }

    // Анимация элементов при загрузке экрана
    private fun animateViewsOnLoad() {
        // Анимация кнопки уведомлений (слева)
        binding.btnNotifications.alpha = 0f
        binding.btnNotifications.translationX = -30f
        binding.btnNotifications.animate()
            .alpha(1f)
            .translationX(0f)
            .setDuration(300)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
        
        // Анимация заголовка (по центру)
        binding.tvProfileTitle.alpha = 0f
        binding.tvProfileTitle.translationY = -20f
        binding.tvProfileTitle.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(100)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
        
        // Анимация иконки настроек (справа)
        binding.ivSettings.alpha = 0f
        binding.ivSettings.translationX = 30f
        binding.ivSettings.animate()
            .alpha(1f)
            .translationX(0f)
            .setDuration(300)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
        
        // Анимация аватарки (масштабирование)
        binding.rlProfilePicture.alpha = 0f
        binding.rlProfilePicture.scaleX = 0.8f
        binding.rlProfilePicture.scaleY = 0.8f
        binding.rlProfilePicture.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(300)
            .setStartDelay(100)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
        
        // Анимация имени и username (fade in)
        binding.tvName.alpha = 0f
        binding.tvUsername.alpha = 0f
        binding.tvName.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(200)
            .start()
        binding.tvUsername.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(250)
            .start()
        
        // Анимация полей ввода (снизу вверх с задержкой)
        val inputFields = listOf(
            binding.tilHeight,
            binding.tilWeight,
            binding.tilBirthDate,
            binding.tilGender,
            binding.tilGoal
        )
        
        inputFields.forEachIndexed { index, field ->
            field.alpha = 0f
            field.translationY = 30f
            field.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(300)
                .setStartDelay(300 + (index * 50).toLong())
                .setInterpolator(android.view.animation.DecelerateInterpolator())
                .start()
        }
        
        // Анимация кнопки подтверждения (снизу вверх)
        binding.btnConfirm.alpha = 0f
        binding.btnConfirm.translationY = 50f
        binding.btnConfirm.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(600)
            .setInterpolator(android.view.animation.DecelerateInterpolator())
            .start()
    }
    
    // Анимация нажатия на кнопку
    private fun animateButtonClick(button: View, action: () -> Unit) {
        // Анимация масштабирования при нажатии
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
        // Останавливаем обработчик при уничтожении view
        colorFixHandler?.removeCallbacks(colorFixRunnable)
        colorFixHandler = null
        com.nutritionhelper.ui.profile.data.NotificationsManager.removeOnUnreadCountChangedListener()
        _binding = null
    }
}


package com.nutritionhelper.ui.ai

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.databinding.ActivityAiAssistantBinding

class AIAssistantActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAiAssistantBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiAssistantBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}












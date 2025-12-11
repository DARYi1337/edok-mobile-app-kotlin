package com.nutritionhelper.ui.ai

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.databinding.ActivityAiChatBinding

class AIChatActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAiChatBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}












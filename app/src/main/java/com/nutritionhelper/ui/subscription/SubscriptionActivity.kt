package com.nutritionhelper.ui.subscription

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.databinding.ActivitySubscriptionBinding

class SubscriptionActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySubscriptionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubscriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}



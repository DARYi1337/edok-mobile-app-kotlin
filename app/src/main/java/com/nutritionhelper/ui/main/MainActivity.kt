package com.nutritionhelper.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.nutritionhelper.R
import com.nutritionhelper.databinding.ActivityMainBinding
import com.nutritionhelper.ui.ai.AIAssistantActivity
import com.nutritionhelper.ui.camera.CameraActivity
import com.nutritionhelper.ui.tracker.TrackerFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        setupCameraButton()
        
        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(TrackerFragment())
        }
    }

    private fun setupBottomNavigation() {
        binding.llHome.setOnClickListener {
            loadFragment(TrackerFragment())
            updateNavigationState(true)
        }

        binding.llAIAssistant.setOnClickListener {
            val intent = Intent(this, AIAssistantActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateNavigationState(isHomeSelected: Boolean) {
        // Update visual state of navigation buttons
        // This is a simple implementation - you can enhance it with proper state management
    }

    private fun setupCameraButton() {
        binding.fabCamera.setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}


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
import com.nutritionhelper.ui.profile.NotificationsFragment
import com.nutritionhelper.ui.profile.ProfileFragment
import com.nutritionhelper.ui.profile.SettingsFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        setupCameraButton()
        
        // Проверяем, нужно ли открыть профиль
        val openProfile = intent.getBooleanExtra("open_profile", false)
        
        // Load default fragment
        if (savedInstanceState == null) {
            if (openProfile) {
                loadProfileFragment()
            } else {
                loadFragment(TrackerFragment())
            }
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
    
    fun loadHomeFragment() {
        loadFragment(TrackerFragment())
    }
    
    fun loadNotificationsFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, NotificationsFragment())
            .addToBackStack(null)
            .commit()
    }
    
    fun loadSettingsFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, SettingsFragment())
            .addToBackStack(null)
            .commit()
    }
    
    fun loadProfileFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ProfileFragment())
            .addToBackStack(null)
            .commit()
    }
}


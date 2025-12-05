package com.nutritionhelper.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.databinding.ActivityLoginBinding
import com.nutritionhelper.ui.auth.ConfirmationCodeActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            // Navigate to confirmation code screen
            val email = binding.etEmail.text.toString().trim()
            val intent = Intent(this, ConfirmationCodeActivity::class.java)
            intent.putExtra("email", email)
            startActivity(intent)
        }

        binding.tvRegister.setOnClickListener {
            // TODO: Navigate to registration screen
        }
    }
}


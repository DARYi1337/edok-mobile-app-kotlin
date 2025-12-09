package com.nutritionhelper.ui.auth

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.databinding.ActivityLoginBinding
import com.nutritionhelper.ui.auth.RegisterActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set bold and underlined text for "Забыли пароль?"
        val forgotPasswordText = SpannableString("Забыли пароль?")
        forgotPasswordText.setSpan(StyleSpan(Typeface.BOLD), 0, forgotPasswordText.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        forgotPasswordText.setSpan(UnderlineSpan(), 0, forgotPasswordText.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        binding.tvForgotPassword.text = forgotPasswordText

        // Set bold and underlined text for "Зарегистрируйтесь"
        val registerText = SpannableString("Зарегистрируйтесь")
        registerText.setSpan(StyleSpan(Typeface.BOLD), 0, registerText.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        registerText.setSpan(UnderlineSpan(), 0, registerText.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        binding.tvRegister.text = registerText

        binding.btnLogin.setOnClickListener {
            // Navigate to confirmation code screen before subscription
            val email = binding.etEmail.text.toString().trim()
            val intent = Intent(this, ConfirmationCodeActivity::class.java)
            intent.putExtra("email", email)
            intent.putExtra("from_registration", false)
            startActivity(intent)
            finish()
        }

        binding.tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}


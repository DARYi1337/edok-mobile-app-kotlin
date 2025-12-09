package com.nutritionhelper.ui.auth

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.snackbar.Snackbar
import com.nutritionhelper.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Format terms text with bold and underline for specific parts
        val termsText = getString(com.nutritionhelper.R.string.terms_agreement)
        val spannable = SpannableString(termsText)
        
        // Find positions of the phrases to format
        val termsStart = termsText.indexOf("Условиями пользования")
        val termsEnd = termsStart + "Условиями пользования".length
        
        val policyStart = termsText.indexOf("Политикой конфиденциальности")
        val policyEnd = policyStart + "Политикой конфиденциальности".length
        
        val fullPhraseStart = termsText.indexOf("Условиями пользования и Политикой конфиденциальности")
        val fullPhraseEnd = fullPhraseStart + "Условиями пользования и Политикой конфиденциальности".length
        
        // Underline the full phrase
        if (fullPhraseStart >= 0 && fullPhraseEnd <= termsText.length) {
            spannable.setSpan(UnderlineSpan(), fullPhraseStart, fullPhraseEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        
        // Make "Условиями пользования" bold (and it will also be underlined from the full phrase span)
        if (termsStart >= 0 && termsEnd <= termsText.length) {
            spannable.setSpan(StyleSpan(Typeface.BOLD), termsStart, termsEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        
        // Make "Политикой конфиденциальности" bold (and it will also be underlined from the full phrase span)
        if (policyStart >= 0 && policyEnd <= termsText.length) {
            spannable.setSpan(StyleSpan(Typeface.BOLD), policyStart, policyEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        
        binding.tvTerms.text = spannable

        // Handle checkbox state change
        binding.cbTerms.setOnCheckedChangeListener { _, isChecked ->
            updateRegisterButton(isChecked)
        }

        // Initialize button state
        updateRegisterButton(binding.cbTerms.isChecked)

        // Handle register button click
        binding.btnRegister.setOnClickListener {
            if (validateFields()) {
                // Navigate to confirmation code screen before subscription
                val email = binding.etEmail.text.toString().trim()
                val intent = Intent(this, ConfirmationCodeActivity::class.java).apply {
                    putExtra("email", email)
                    putExtra("from_registration", true)
                }
                startActivity(intent)
                finish()
            }
        }
    }

    private fun validateFields(): Boolean {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()

        return name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && confirmPassword.isNotEmpty()
    }

    private fun updateRegisterButton(isChecked: Boolean) {
        if (isChecked) {
            // Green background with dark text (like login button)
            binding.btnRegister.background =
                ContextCompat.getDrawable(this, com.nutritionhelper.R.drawable.rounded_button_background)
            binding.btnRegister.setTextColor(
                ContextCompat.getColor(this, com.nutritionhelper.R.color.dark_grey)
            )
            binding.btnRegister.alpha = 1f
            binding.btnRegister.isEnabled = true
        } else {
            // Grey background with darker text for visibility
            binding.btnRegister.background =
                ContextCompat.getDrawable(this, com.nutritionhelper.R.drawable.rounded_button_background_grey)
            binding.btnRegister.setTextColor(
                ContextCompat.getColor(this, com.nutritionhelper.R.color.medium_grey)
            )
            binding.btnRegister.alpha = 0.7f
            binding.btnRegister.isEnabled = false
        }
    }
}


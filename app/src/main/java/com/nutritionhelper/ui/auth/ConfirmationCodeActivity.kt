package com.nutritionhelper.ui.auth

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.nutritionhelper.R
import com.nutritionhelper.databinding.ActivityConfirmationCodeBinding
import com.nutritionhelper.ui.subscription.SubscriptionActivity

class ConfirmationCodeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConfirmationCodeBinding
    private val codeInputs = mutableListOf<EditText>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfirmationCodeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        codeInputs.addAll(listOf(
            binding.etCode1,
            binding.etCode2,
            binding.etCode3,
            binding.etCode4
        ))

        // Get email from intent or use default
        val email = intent.getStringExtra("email") ?: "example@email.com"
        val fromRegistration = intent.getBooleanExtra("from_registration", false)
        binding.tvSubtitle.text = getString(R.string.code_sent_to, email)

        setupCodeInputs()
        setupFocusListeners()
        
        // Set focus on first input field
        binding.etCode1.requestFocus()
        
        binding.btnContinue.setOnClickListener {
            val enteredCode = getEnteredCode()
            if (enteredCode == "7523") {
                val intent = Intent(this, SubscriptionActivity::class.java).apply {
                    putExtra("from_registration", fromRegistration)
                    putExtra("email", email)
                }
                startActivity(intent)
                finish()
            } else {
                showErrorSnackbar()
            }
        }

        binding.tvSendAgain.setOnClickListener {
            // TODO: Resend code
        }
    }

    private fun setupCodeInputs() {
        codeInputs.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < codeInputs.size - 1) {
                        codeInputs[index + 1].requestFocus()
                    }
                }
            })
        }
    }

    private fun setupFocusListeners() {
        codeInputs.forEach { editText ->
            editText.setOnFocusChangeListener { view, hasFocus ->
                if (hasFocus) {
                    view.setBackgroundResource(R.drawable.code_input_background_active)
                } else {
                    view.setBackgroundResource(R.drawable.code_input_background)
                }
            }
        }
    }

    private fun getEnteredCode(): String {
        return codeInputs.joinToString("") { it.text.toString() }
    }

    private fun showErrorSnackbar() {
        Snackbar.make(
            binding.root,
            getString(R.string.invalid_code),
            Snackbar.LENGTH_LONG
        ).show()
    }

}


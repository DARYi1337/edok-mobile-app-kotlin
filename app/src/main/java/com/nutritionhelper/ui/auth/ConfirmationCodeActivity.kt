package com.nutritionhelper.ui.auth

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.nutritionhelper.R
import com.nutritionhelper.databinding.ActivityConfirmationCodeBinding
import com.nutritionhelper.ui.main.MainActivity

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
        binding.tvSubtitle.text = getString(R.string.code_sent_to, email)

        setupCodeInputs()
        setupKeypad()
        
        binding.btnContinue.setOnClickListener {
            val intent = Intent(this, com.nutritionhelper.ui.main.MainActivity::class.java)
            startActivity(intent)
            finish()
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

    private fun setupKeypad() {
        val numberButtons = listOf(
            binding.btnKey1, binding.btnKey2, binding.btnKey3,
            binding.btnKey4, binding.btnKey5, binding.btnKey6,
            binding.btnKey7, binding.btnKey8, binding.btnKey9,
            binding.btnKey0
        )

        numberButtons.forEach { button ->
            button.setOnClickListener {
                val focusedInput = codeInputs.firstOrNull { it.hasFocus() } ?: codeInputs[0]
                if (focusedInput.text.isEmpty()) {
                    focusedInput.setText(button.text)
                    val currentIndex = codeInputs.indexOf(focusedInput)
                    if (currentIndex < codeInputs.size - 1) {
                        codeInputs[currentIndex + 1].requestFocus()
                    }
                }
            }
        }

        binding.btnBackspace.setOnClickListener {
            val focusedInput = codeInputs.lastOrNull { it.text.isNotEmpty() } ?: codeInputs.last()
            focusedInput.text.clear()
            focusedInput.requestFocus()
        }
    }
}


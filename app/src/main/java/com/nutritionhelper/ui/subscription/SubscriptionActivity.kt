package com.nutritionhelper.ui.subscription

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Paint
import android.os.Bundle
import android.util.TypedValue
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.snackbar.Snackbar
import com.nutritionhelper.R
import com.nutritionhelper.databinding.ActivitySubscriptionBinding
import com.nutritionhelper.ui.main.MainActivity
import kotlin.math.max

class SubscriptionActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySubscriptionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubscriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPriceStyling()
        setupSelections()
        setupSubscribeButton()
        setupTrialLater()
    }

    private fun setupPriceStyling() {
        binding.tvOldPrice.paintFlags =
            binding.tvOldPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
    }

    private fun setupSelections() {
        selectAnnual()

        binding.cardAnnual.setOnClickListener { selectAnnual() }
        binding.cardMonthly.setOnClickListener { selectMonthly() }
        binding.rbAnnual.setOnClickListener { selectAnnual() }
        binding.rbMonthly.setOnClickListener { selectMonthly() }
    }

    private fun selectAnnual() {
        binding.rbAnnual.isChecked = true
        binding.rbMonthly.isChecked = false
        binding.cardAnnual.setCardBackgroundColor(
            ContextCompat.getColor(this, R.color.subscription_card_primary)
        )
        binding.cardAnnual.cardElevation = 6f
        binding.cardAnnual.strokeWidth = 0

        binding.cardMonthly.setCardBackgroundColor(
            ContextCompat.getColor(this, R.color.white)
        )
        binding.cardMonthly.cardElevation = 2f
        binding.cardMonthly.strokeWidth = defaultStrokeWidth()

        binding.rbAnnual.buttonTintList =
            ColorStateList.valueOf(ContextCompat.getColor(this, R.color.light_green))
        binding.rbMonthly.buttonTintList =
            ColorStateList.valueOf(ContextCompat.getColor(this, R.color.medium_grey))
    }

    private fun selectMonthly() {
        binding.rbAnnual.isChecked = false
        binding.rbMonthly.isChecked = true
        binding.cardAnnual.setCardBackgroundColor(
            ContextCompat.getColor(this, R.color.white)
        )
        binding.cardAnnual.cardElevation = 2f
        binding.cardAnnual.strokeWidth = defaultStrokeWidth()

        binding.cardMonthly.setCardBackgroundColor(
            ContextCompat.getColor(this, R.color.subscription_card_primary)
        )
        binding.cardMonthly.cardElevation = 6f
        binding.cardMonthly.strokeWidth = 0

        binding.rbAnnual.buttonTintList =
            ColorStateList.valueOf(ContextCompat.getColor(this, R.color.medium_grey))
        binding.rbMonthly.buttonTintList =
            ColorStateList.valueOf(ContextCompat.getColor(this, R.color.light_green))
    }

    private fun setupSubscribeButton() {
        binding.btnSubscribe.setOnClickListener {
            showSubscriptionSnackbar()
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                putExtra("from_subscription", true)
            }
            startActivity(intent)
            finish()
        }
    }

    private fun setupTrialLater() {
        // underline to indicate clickability
        binding.tvTrialLater.paintFlags =
            binding.tvTrialLater.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        binding.tvTrialLater.setOnClickListener {
            showSubscriptionSnackbar()
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                putExtra("from_subscription", true)
            }
            startActivity(intent)
            finish()
        }
    }

    private fun showSubscriptionSnackbar() {
        Snackbar.make(
            binding.root,
            getString(R.string.subscription_success_message),
            Snackbar.LENGTH_LONG
        ).show()
    }

    private fun defaultStrokeWidth(): Int {
        val px = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            1f,
            resources.displayMetrics
        ).toInt()
        return max(1, px)
    }
}











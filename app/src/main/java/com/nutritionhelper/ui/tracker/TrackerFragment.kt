package com.nutritionhelper.ui.tracker

import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.nutritionhelper.R
import com.nutritionhelper.databinding.FragmentTrackerBinding

data class NutritionData(
    val calories: Int,
    val caloriesProgress: Int, // 0-100
    val protein: Int, // in grams
    val proteinProgress: Int, // 0-100
    val carbs: Int, // in grams
    val carbsProgress: Int, // 0-100
    val fats: Int, // in grams
    val fatsProgress: Int // 0-100
)

data class FoodItem(
    val name: String,
    val weight: String,
    val nutrition: String,
    val imageResId: Int // Drawable resource ID
)

class TrackerFragment : Fragment() {
    private var _binding: FragmentTrackerBinding? = null
    private val binding get() = _binding!!

    private var selectedDateIndex = 6 // Default to day 7 (index 6)

    // Sample data for each day (7 days)
    private val nutritionData = mapOf(
        0 to NutritionData(1800, 72, 120, 60, 180, 75, 80, 65),
        1 to NutritionData(2100, 84, 140, 70, 200, 83, 90, 72),
        2 to NutritionData(1900, 76, 130, 65, 190, 79, 85, 68),
        3 to NutritionData(2200, 88, 150, 75, 210, 88, 95, 76),
        4 to NutritionData(2000, 80, 135, 68, 195, 81, 88, 70),
        5 to NutritionData(2300, 92, 160, 80, 220, 92, 100, 80),
        6 to NutritionData(2500, 100, 150, 75, 150, 75, 150, 75) // Current day
    )

    // Food items for each day (7 days, 3 foods per day)
    private val foodItemsData = mapOf(
        0 to listOf(
            FoodItem("Овсянка", "150г", "150 ккал • 5г белка • 27г углеводов • 3г жиров", R.drawable.food_oatmeal),
            FoodItem("Яблоко", "200г", "104 ккал • 0.5г белка • 28г углеводов", R.drawable.food_apple),
            FoodItem("Йогурт", "200г", "120 ккал • 10г белка • 15г углеводов • 3г жиров", R.drawable.food_yogurt)
        ),
        1 to listOf(
            FoodItem("Омлет", "200г", "280 ккал • 18г белка • 2г углеводов • 22г жиров", R.drawable.food_omelet),
            FoodItem("Тост", "100г", "265 ккал • 9г белка • 49г углеводов • 3г жиров", R.drawable.food_toast),
            FoodItem("Салат", "250г", "85 ккал • 3г белка • 12г углеводов • 2г жиров", R.drawable.food_salad)
        ),
        2 to listOf(
            FoodItem("Куриная грудка", "200г", "330 ккал • 62г белка • 0г углеводов • 7г жиров", R.drawable.food_chicken_breast),
            FoodItem("Рис", "150г", "195 ккал • 4г белка • 45г углеводов • 0.5г жиров", R.drawable.food_rice),
            FoodItem("Овощи", "200г", "80 ккал • 3г белка • 15г углеводов • 1г жиров", R.drawable.food_vegetables)
        ),
        3 to listOf(
            FoodItem("Лосось", "200г", "412 ккал • 40г белка • 0г углеводов • 26г жиров", R.drawable.food_salmon),
            FoodItem("Картофель", "200г", "164 ккал • 4г белка • 37г углеводов • 0.2г жиров", R.drawable.food_potato),
            FoodItem("Брокколи", "150г", "51 ккал • 4г белка • 10г углеводов • 0.6г жиров", R.drawable.food_broccoli)
        ),
        4 to listOf(
            FoodItem("Паста", "200г", "220 ккал • 8г белка • 43г углеводов • 1г жиров", R.drawable.food_pasta),
            FoodItem("Соус", "100г", "120 ккал • 2г белка • 8г углеводов • 9г жиров", R.drawable.food_sauce),
            FoodItem("Сыр", "50г", "200 ккал • 12г белка • 1г углеводов • 16г жиров", R.drawable.food_cheese)
        ),
        5 to listOf(
            FoodItem("Стейк", "250г", "625 ккал • 62г белка • 0г углеводов • 35г жиров", R.drawable.food_steak),
            FoodItem("Гречка", "150г", "198 ккал • 6г белка • 40г углеводов • 1г жиров", R.drawable.food_buckwheat),
            FoodItem("Огурцы", "200г", "32 ккал • 1.3г белка • 6г углеводов • 0.2г жиров", R.drawable.food_cucumbers)
        ),
        6 to listOf(
            FoodItem("Бананы", "100г", "89 ккал • 1.1г белка • 23г углеводов", R.drawable.food_bananas),
            FoodItem("Борщ", "250г", "75 ккал • 3г белка • 8г углеводов • 2г жиров", R.drawable.food_borscht),
            FoodItem("Пицца", "300г", "750 ккал • 30г белка • 90г углеводов • 25г жиров", R.drawable.food_pizza)
        )
    )

    private val dateItems = mutableListOf<View>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupDateSelector()
        updateNutritionDisplay(selectedDateIndex)
        updateFoodItems(selectedDateIndex)
    }

    private fun setupDateSelector() {
        dateItems.clear()
        dateItems.add(binding.dateItem1)
        dateItems.add(binding.dateItem2)
        dateItems.add(binding.dateItem3)
        dateItems.add(binding.dateItem4)
        dateItems.add(binding.dateItem5)
        dateItems.add(binding.dateItem6)
        dateItems.add(binding.dateItem7)

        dateItems.forEachIndexed { index, dateItem ->
            dateItem.setOnClickListener {
                selectDate(index)
            }
        }

        // Set initial selected state
        updateDateSelection(selectedDateIndex)
    }

    private fun selectDate(index: Int) {
        selectedDateIndex = index
        updateDateSelection(index)
        updateNutritionDisplay(index)
        updateFoodItems(index)
    }

    private fun updateDateSelection(selectedIndex: Int) {
        val selectedBackground = ContextCompat.getDrawable(requireContext(), R.drawable.selected_date_background)
        val selectedTextColor = ContextCompat.getColor(requireContext(), R.color.dark_grey)
        val lightGreyColor = ContextCompat.getColor(requireContext(), R.color.light_grey)

        dateItems.forEachIndexed { index, dateItem ->
            if (dateItem is android.view.ViewGroup) {
                val dayText = dateItem.getChildAt(0) as? android.widget.TextView
                val dateText = dateItem.getChildAt(1) as? android.widget.TextView

                if (index == selectedIndex) {
                    // Animate selection
                    animateDateSelection(dateItem, dayText, dateText, selectedBackground, selectedTextColor)
                } else {
                    // Animate deselection
                    animateDateDeselection(dateItem, dayText, dateText, lightGreyColor)
                }
            }
        }
    }

    private fun animateDateSelection(
        dateItem: android.view.ViewGroup,
        dayText: android.widget.TextView?,
        dateText: android.widget.TextView?,
        background: android.graphics.drawable.Drawable?,
        textColor: Int
    ) {
        // Scale animation
        val scaleX = ObjectAnimator.ofFloat(dateItem, "scaleX", 0.9f, 1.0f)
        val scaleY = ObjectAnimator.ofFloat(dateItem, "scaleY", 0.9f, 1.0f)
        scaleX.duration = 200
        scaleY.duration = 200
        scaleX.interpolator = DecelerateInterpolator()
        scaleY.interpolator = DecelerateInterpolator()

        // Background and text style/color
        dateItem.background = background
        dayText?.apply {
            setTextColor(textColor)
            setTypeface(typeface, Typeface.BOLD)
        }
        dateText?.apply {
            setTextColor(textColor)
            setTypeface(typeface, Typeface.BOLD)
        }

        val animatorSet = AnimatorSet()
        animatorSet.playTogether(scaleX, scaleY)
        animatorSet.start()
    }

    private fun animateDateDeselection(
        dateItem: android.view.ViewGroup,
        dayText: android.widget.TextView?,
        dateText: android.widget.TextView?,
        textColor: Int
    ) {
        // Scale animation
        val scaleX = ObjectAnimator.ofFloat(dateItem, "scaleX", 1.0f, 0.95f, 1.0f)
        val scaleY = ObjectAnimator.ofFloat(dateItem, "scaleY", 1.0f, 0.95f, 1.0f)
        scaleX.duration = 150
        scaleY.duration = 150

        // Background and text style/color
        dateItem.background = null
        dayText?.apply {
            setTextColor(textColor)
            setTypeface(typeface, Typeface.NORMAL)
        }
        dateText?.apply {
            setTextColor(textColor)
            setTypeface(typeface, Typeface.NORMAL)
        }

        val animatorSet = AnimatorSet()
        animatorSet.playTogether(scaleX, scaleY)
        animatorSet.start()
    }

    private fun updateNutritionDisplay(dateIndex: Int) {
        val data = nutritionData[dateIndex] ?: nutritionData[6]!!

        // Animate calories
        animateValueChange(binding.tvCaloriesValue, data.calories.toString())
        animateProgressBar(binding.progressCalories, data.caloriesProgress)

        // Animate protein
        animateValueChange(binding.tvProteinValue, "${data.protein}г")
        animateProgressBar(binding.progressProtein, data.proteinProgress)

        // Animate carbs
        animateValueChange(binding.tvCarbsValue, "${data.carbs}г")
        animateProgressBar(binding.progressCarbs, data.carbsProgress)

        // Animate fats
        animateValueChange(binding.tvFatsValue, "${data.fats}г")
        animateProgressBar(binding.progressFats, data.fatsProgress)
    }

    private fun animateValueChange(textView: android.widget.TextView, newValue: String) {
        // Fade out animation
        val fadeOut = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.3f)
        fadeOut.duration = 150

        // Fade in animation
        val fadeIn = ObjectAnimator.ofFloat(textView, "alpha", 0.3f, 1.0f)
        fadeIn.duration = 150

        fadeOut.addListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                textView.text = newValue
                fadeIn.start()
            }
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {}
        })

        fadeOut.start()
    }

    private fun animateProgressBar(progressBar: android.widget.ProgressBar, targetProgress: Int) {
        val currentProgress = progressBar.progress
        val animator = ValueAnimator.ofInt(currentProgress, targetProgress)
        animator.duration = 400
        animator.interpolator = DecelerateInterpolator()
        
        animator.addUpdateListener { animation ->
            val animatedValue = animation.animatedValue as Int
            progressBar.progress = animatedValue
        }
        
        animator.start()
    }

    private fun updateFoodItems(dateIndex: Int) {
        val foods = foodItemsData[dateIndex] ?: foodItemsData[6]!!

        // Animate food item 1
        animateFoodItem(
            binding.tvFood1Name,
            binding.tvFood1Weight,
            binding.tvFood1Nutrition,
            binding.ivFood1,
            foods[0]
        )

        // Animate food item 2
        animateFoodItem(
            binding.tvFood2Name,
            binding.tvFood2Weight,
            binding.tvFood2Nutrition,
            binding.ivFood2,
            foods[1]
        )

        // Animate food item 3
        animateFoodItem(
            binding.tvFood3Name,
            binding.tvFood3Weight,
            binding.tvFood3Nutrition,
            binding.ivFood3,
            foods[2]
        )
    }

    private fun animateFoodItem(
        nameView: android.widget.TextView,
        weightView: android.widget.TextView,
        nutritionView: android.widget.TextView,
        imageView: android.widget.ImageView,
        food: FoodItem
    ) {
        // Fade out animation
        val fadeOut = ObjectAnimator.ofFloat(nameView, "alpha", 1.0f, 0.3f)
        fadeOut.duration = 150

        // Fade in animation
        val fadeIn = ObjectAnimator.ofFloat(nameView, "alpha", 0.3f, 1.0f)
        fadeIn.duration = 150

        fadeOut.addListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                nameView.text = food.name
                weightView.text = food.weight
                nutritionView.text = food.nutrition
                imageView.setImageResource(food.imageResId)
                
                // Animate all text views together
                val fadeInSet = AnimatorSet()
                fadeInSet.playTogether(
                    ObjectAnimator.ofFloat(nameView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(weightView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(nutritionView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(imageView, "alpha", 0.3f, 1.0f)
                )
                fadeInSet.duration = 150
                fadeInSet.start()
            }
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {}
        })

        // Start fade out for all views
        val fadeOutSet = AnimatorSet()
        fadeOutSet.playTogether(
            ObjectAnimator.ofFloat(nameView, "alpha", 1.0f, 0.3f),
            ObjectAnimator.ofFloat(weightView, "alpha", 1.0f, 0.3f),
            ObjectAnimator.ofFloat(nutritionView, "alpha", 1.0f, 0.3f),
            ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.3f)
        )
        fadeOutSet.duration = 150
        fadeOutSet.addListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                nameView.text = food.name
                weightView.text = food.weight
                nutritionView.text = food.nutrition
                imageView.setImageResource(food.imageResId)
                
                // Fade in
                val fadeInSet = AnimatorSet()
                fadeInSet.playTogether(
                    ObjectAnimator.ofFloat(nameView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(weightView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(nutritionView, "alpha", 0.3f, 1.0f),
                    ObjectAnimator.ofFloat(imageView, "alpha", 0.3f, 1.0f)
                )
                fadeInSet.duration = 150
                fadeInSet.start()
            }
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {}
        })
        fadeOutSet.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

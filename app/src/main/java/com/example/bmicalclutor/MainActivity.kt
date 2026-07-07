package com.example.bmicalclutor

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bmicalclutor.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {
            calculateBMI()
        }
    }

    private fun calculateBMI() {
        val weightStr = binding.etWeight.text.toString()
        val feetStr = binding.etFeet.text.toString()
        val inchesStr = binding.etInches.text.toString()

        if (weightStr.isEmpty() || feetStr.isEmpty()) {
            binding.tvResult.text = "0.0"
            binding.tvCategory.text = "Please enter values"
            return
        }

        val weight = weightStr.toFloatOrNull() ?: 0f
        val feet = feetStr.toFloatOrNull() ?: 0f
        val inches = inchesStr.toFloatOrNull() ?: 0f

        if (weight > 0 && (feet > 0 || inches > 0)) {
            // Convert feet and inches to meters
            val totalInches = (feet * 12) + inches
            val heightM = (totalInches * 2.54f) / 100

            val bmi = weight / (heightM * heightM)
            
            binding.tvResult.text = String.format(java.util.Locale.getDefault(), "%.1f", bmi)
            val (category, color) = getCategoryInfo(bmi)
            binding.tvCategory.text = category
            binding.tvResult.setTextColor(color)
            
            // Scroll to result
            binding.root.post {
                (binding.root as? android.widget.ScrollView)?.fullScroll(android.view.View.FOCUS_DOWN)
            }
        } else {
            binding.tvResult.text = "0.0"
            binding.tvCategory.text = getString(R.string.invalid_input)
            binding.tvResult.setTextColor(android.graphics.Color.RED)
        }
    }

    private fun getCategoryInfo(bmi: Float): Pair<String, Int> {
        return when {
            bmi < 18.5 -> "Underweight" to android.graphics.Color.parseColor("#3498db") // Elegant Blue
            bmi < 25.0 -> "Ideal Weight" to android.graphics.Color.parseColor("#2ecc71") // Elegant Green
            bmi < 30.0 -> "Overweight" to android.graphics.Color.parseColor("#f1c40f") // Elegant Yellow
            else -> "Obese" to android.graphics.Color.parseColor("#e74c3c") // Elegant Red
        }
    }
}

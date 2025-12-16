package com.example.bmivm

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import java.util.Locale


class BmiViewModel: ViewModel() {

    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() {
            return heightInput.toFloatOrNull() ?: 0f
        }

    private val weight: Float
        get() {
            return weightInput.toFloatOrNull() ?: 0f
        }


    val result: Float
        get() {
            return if (height > 0 && weight > 0) {
                weight / (height * height)
            } else {
                return 0f
            }
        }

    val formattedResult: String
        get() = String.format(Locale.US, "%.1f", result)


}
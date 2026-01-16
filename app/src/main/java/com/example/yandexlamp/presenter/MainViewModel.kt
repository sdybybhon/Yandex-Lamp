package com.example.yandexlamp.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexlamp.domain.BulbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: BulbRepository
) : ViewModel() {
    // дада я)))
    private val hardColors = listOf(
        "red", "green", "blue", "white", "teal",
        "brown", "coral", "cyan", "gold", "yellow",
        "indigo", "maroon", "mediumpurple", "pink",
        "peru", "seagreen", "slateblue", "tomato", "purple"
    )

    private var currentBrightness = 50
    private var isOn = false

    fun getAvailableColors(): List<String> = hardColors

    fun turnOn() {
        viewModelScope.launch {
            val success = repository.turnOn()
            if (success) {
                isOn = true
            }
        }
    }

    fun turnOff() {
        viewModelScope.launch {
            val success = repository.turnOff()
            if (success) {
                isOn = false
            }
        }
    }

    fun getCurrentBrightness(): Int = currentBrightness

    fun setBrightness(level: Int) {
        viewModelScope.launch {
            val clampedLevel = level.coerceIn(0, 100)
            val success = repository.setBrightness(clampedLevel)
            if (success) {
                currentBrightness = clampedLevel
            }
        }
    }

    fun setColor(color: String) {
        viewModelScope.launch {
            if (hardColors.contains(color)) {
                repository.setColor(color)
            }
        }
    }

    fun isLampOn(): Boolean = isOn
}
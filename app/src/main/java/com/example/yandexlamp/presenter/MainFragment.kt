package com.example.yandexlamp.presenter

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.yandexlamp.R
import com.example.yandexlamp.databinding.FragmentMainBinding
import dev.androidbroadcast.vbpd.viewBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainFragment : Fragment(R.layout.fragment_main) {

    private val binding: FragmentMainBinding by viewBinding(FragmentMainBinding::bind)
    private val viewModel: MainViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
    }

    private fun setupUI() {
        updateLampStatus()

        binding.turnOnButton.setOnClickListener {
            lifecycleScope.launch {
                viewModel.turnOn()
                delay(300)
                updateLampStatus()
                showStatus("Лампа включена")
            }
        }

        binding.turnOffButton.setOnClickListener {
            lifecycleScope.launch {
                viewModel.turnOff()
                delay(300)
                updateLampStatus()
                showStatus("Лампа выключена")
            }
        }

        binding.brightnessEditText.setText(viewModel.getCurrentBrightness().toString())

        binding.brightnessApplyButton.setOnClickListener {
            updateBrightness()
        }

        binding.brightnessEditText.setOnEditorActionListener { _, _, _ ->
            updateBrightness()
            true
        }

        binding.brightnessEditText.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                updateBrightness()
            }
        }

        val colors = viewModel.getAvailableColors()
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            colors
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.colorSpinner.adapter = adapter

        binding.colorApplyButton.setOnClickListener {
            val selectedColor = binding.colorSpinner.selectedItem as? String
            selectedColor?.let {
                lifecycleScope.launch {
                    viewModel.setColor(it)
                    showStatus("Цвет установлен: $it")
                }
            }
        }
    }

    private fun updateLampStatus() {
        val isOn = viewModel.isLampOn()

        if (isOn) {
            binding.lampStatusTextView.text = "Лампа включена"
            binding.lampStatusTextView.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_light))
            binding.turnOnButton.isEnabled = false
            binding.turnOffButton.isEnabled = true

            binding.turnOnButton.alpha = 0.7f
            binding.turnOffButton.alpha = 1.0f
        } else {
            binding.lampStatusTextView.text = "Лампа выключена"
            binding.lampStatusTextView.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_red_light))
            binding.turnOnButton.isEnabled = true
            binding.turnOffButton.isEnabled = false

            binding.turnOnButton.alpha = 1.0f
            binding.turnOffButton.alpha = 0.7f
        }
    }

    private fun updateBrightness() {
        val brightnessText = binding.brightnessEditText.text.toString()
        val brightness = brightnessText.toIntOrNull()?.coerceIn(0, 100) ?: 50

        if (brightnessText.isNotEmpty()) {
            lifecycleScope.launch {
                viewModel.setBrightness(brightness)
                delay(300)
                binding.brightnessEditText.setText(brightness.toString())
                showStatus("Яркость установлена: $brightness")
            }
        }
    }

    private fun showStatus(message: String) {
        binding.statusTextView.text = message
    }
}
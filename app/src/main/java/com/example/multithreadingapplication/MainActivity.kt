package com.example.multithreadingapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.multithreadingapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm: MyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnLoadData.setOnClickListener {
            vm.loadData()
        }

        vm.uiState.observe(this){
            state -> render(state)
        }

        Log.d(TAG, "onCreate: $this")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: $this")
    }


    private fun render(state: UiState){
        binding.btnLoadData.isEnabled = state.isButtonEnabled
        binding.progressBar.visibility = if (state.showProgress) View.VISIBLE else View.GONE
        binding.tvCityValue.text = state.city
        binding.tvTemperatureValue.text = state.temperature?.toString() ?: ""
    }


    companion object {
        val TAG = "XXXX"
    }
}
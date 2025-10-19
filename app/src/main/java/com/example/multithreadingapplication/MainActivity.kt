package com.example.multithreadingapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.multithreadingapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnLoadData.setOnClickListener {
//            lifecycleScope.launch {
                loadData()
//            }

//            val coroutineScope = CoroutineScope(Dispatchers.Main)
//            coroutineScope.launch {
//                loadData()
//            }
        }

    }

    private fun loadData() {

        Log.d(TAG, "loadData: start ${this@MainActivity}")

        // TODO:

        // on Start:
            // disable button "load data"
        binding.btnLoadData.isEnabled = false

            // show progress bar
        binding.progressBar.visibility = View.VISIBLE

            // clear City
        binding.tvCityValue.text = ""

            // clear Temperature
        binding.tvTemperatureValue.text = ""
            // show Toast that data is started loading.


        val job_city: Deferred<String> = lifecycleScope.async(Dispatchers.IO) {
            // on Progress
            // load City
            val city: String = loadCity()

            city // return city
        }

        val job_temperature: Deferred<Int> = lifecycleScope.async(Dispatchers.IO) {
            // then load temperature for loaded City,
            val temperature: Int = loadTemperature()

            temperature
        }

        lifecycleScope.launch {
//            job_city.join()
//            job_temperature.join()

            val city: String = job_city.await()
            val temperature: Int = job_temperature.await()

            // and set it into correspondent text view
            binding.tvCityValue.text = city

            // and set it into correspondent text view
            binding.tvTemperatureValue.text = temperature.toString()

            // we rich this point after job_city and job_temperature have finished their duties
            binding.progressBar.visibility = View.GONE
            // enable button "load data"
            binding.btnLoadData.isEnabled = true

            Log.d(TAG, "loadData: finish ${this@MainActivity}")
        }


    }

    private suspend fun loadCity(): String {
//        withContext(Dispatchers.IO){
//            Thread.sleep(3_000)
//        } // simulate loading ...
        val delay_time = Random.nextInt(2_000, 4_000).toLong()
        delay(delay_time)

        return "Kyiv"
    }

    private suspend fun loadTemperature(): Int {
//        Thread.sleep(3_000) // simulate loading ...
        val delay_time = Random.nextInt(2_000, 4_000).toLong()
        delay(delay_time)

        return 9
    }


    companion object {
        val TAG = "XXXX"
    }
}
package com.example.multithreadingapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.multithreadingapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.concurrent.thread
import kotlin.coroutines.Continuation
import kotlin.coroutines.suspendCoroutine

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnLoadData.setOnClickListener {
            CoroutineScope(Dispatchers.Main).launch {
                loadData()
            }
//            loadDataWithoutCoroutines(1)
        }

    }

    private fun loadDataWithoutCoroutines(step: Int, parametr: Any? = null) {

        Log.d(TAG, "loadData: start ${this@MainActivity}")

        when (step) {
            1 -> {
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
                Toast.makeText(this, "Data loading started", Toast.LENGTH_SHORT).show()

                // on Progress
                // load City
                loadCityWithoutCoroutines { city: String ->
                    runOnUiThread {
                        loadDataWithoutCoroutines(2, city)
                    }
                }
            }

            2 -> {
                val city = (parametr as String)
                // and set it into correspondent text view
                binding.tvCityValue.text = city
                // then load temperature for loaded City,
                loadTemperatureWithoutCoroutines(city) { temp: Int ->
                    runOnUiThread {
                        loadDataWithoutCoroutines(3, 9)
                    }
                }
            }

            3 -> {
                val temperature = (parametr as Int)
                // and set it into correspondent text view
                binding.tvTemperatureValue.text = temperature.toString()

                // on Finish:
                // hide progress bar
                binding.progressBar.visibility = View.GONE
                // enable button "load data"
                binding.btnLoadData.isEnabled = true
            }
        }



        Log.d(TAG, "loadData: finish ${this@MainActivity}")
    }



    private suspend fun loadData() {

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

        // on Progress
            // load City
        val city: String = loadCityWithoutCoroutinesWrapper()
                // and set it into correspondent text view
        binding.tvCityValue.text = city
            // then load temperature for loaded City,
        val temperature: Int = loadTemperature(city)
                // and set it into correspondent text view
        binding.tvTemperatureValue.text = temperature.toString()

                // on Finish:
            // hide progress bar
        binding.progressBar.visibility = View.GONE
            // enable button "load data"
        binding.btnLoadData.isEnabled = true

        Log.d(TAG, "loadData: finish ${this@MainActivity}")
    }

    private suspend fun loadCity(): String {
//        Thread.sleep(3_000)
        delay(3_000)

        return "Kyiv"
    }

    private suspend fun loadTemperature(city: String): Int {
//        Thread.sleep(3_000) // simulate loading ...
        delay(3_000)

        return 9
    }

    private suspend fun loadCityWithoutCoroutinesWrapper(): String{
        return suspendCoroutine { it: Continuation<String> ->
            loadCityWithoutCoroutines{ city ->
                it.resumeWith(Result.success(city))
//                city
            }
        }
    }

    private fun loadCityWithoutCoroutines(callback: (String) -> Unit){
        thread {
            Thread.sleep(3_000) // simulate loading ...
            callback("Kyiv")
        }
    }

    private fun loadTemperatureWithoutCoroutines(city: String, callback: (Int) -> Unit){
        thread {
            Thread.sleep(3_000) // simulate loading ...
            callback(9)
        }
    }


    companion object {
        val TAG = "XXXX"
    }
}
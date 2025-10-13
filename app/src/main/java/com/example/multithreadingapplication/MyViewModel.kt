package com.example.multithreadingapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class UiState(
    val isLoading: Boolean = false,
    val city: String = "",
    val temperature: Int? = null,
){
    val isButtonEnabled : Boolean get() = !isLoading
    val showProgress: Boolean get() = isLoading
}

class MyViewModel: ViewModel() {
    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> = _uiState

    fun loadData(){
        val curr = _uiState.value ?: UiState()
        if (curr.isLoading) return

        viewModelScope.launch {
            setState { it.copy(isLoading = true, city = "", temperature = null) }

            val city = loadCity()
            setState { it.copy(city = city) }

            val temperature = loadTemperature(city)
            setState { it.copy(temperature = temperature, isLoading = false) }
        }
    }

    private fun setState(reducer: (UiState) -> UiState) {
        _uiState.value = reducer(_uiState.value ?: UiState())
    }

    private suspend fun loadCity(): String = withContext(Dispatchers.IO){
            delay(3_000)
            "Kyiv"
        }

    private suspend fun loadTemperature(city: String): Int = withContext(Dispatchers.IO){
        delay(3_000)
        9
    }
}


package com.example.climaappcoroutine

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * ESTADO DE LA UI
 * Representa qué se debe mostrar en la pantalla en un momento dado.
 */
data class WeatherUiState(
    val weatherResult: String = "Presiona el botón para ver el clima",
    val isLoading: Boolean = false
)

/**
 * CAPA VIEWMODEL
 * Actúa como puente entre el Repositorio (datos) y la Vista (UI).
 * Maneja el estado de la pantalla y sobrevive a cambios de configuración.
 */
class WeatherViewModel : ViewModel() {
    
    // El ViewModel se comunica con el Repositorio
    private val repository = WeatherRepository()

    // Estado observable por la UI
    var uiState by mutableStateOf(WeatherUiState())
        private set

    fun consultarClima() {
        // Lanzamos una corrutina en el scope del ViewModel.
        // Por defecto, esto inicia en el Hilo Principal (Main Thread).
        viewModelScope.launch {
            // 1. Cambiamos el estado a "Cargando"
            uiState = uiState.copy(isLoading = true, weatherResult = "Cargando clima...")

            // 2. Pedimos los datos al repositorio.
            // El repositorio se encargará de cambiar a Dispatchers.IO internamente.
            val resultado = repository.fetchWeather()

            // 3. Cuando el repositorio termina, recibimos el resultado aquí.
            // Seguimos en el Hilo Principal, así que actualizamos el estado de forma segura.
            uiState = uiState.copy(isLoading = false, weatherResult = resultado)
        }
    }
}

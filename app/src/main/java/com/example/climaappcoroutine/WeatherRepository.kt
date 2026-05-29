package com.example.climaappcoroutine

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext


class WeatherRepository {

    suspend fun fetchWeather(): String {
        // Dispatchers.IO: Hilo optimizado para entrada/salida (Internet, Base de datos).
        // Usamos withContext para asegurar que esta operación NO bloquee el hilo principal.
        return withContext(Dispatchers.IO) {
            delay(3000) // Simulación de una llamada a una API de clima
            "Clima actual: 20°C"
        }
    }
}

package com.example.climaappcoroutine

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.climaappcoroutine.ui.theme.ClimaAppCoroutineTheme

/**
 * CAPA VISTA (View)
 * 
 * MainActivity solo se encarga de iniciar la UI de Compose.
 * No contiene lógica de negocio ni de hilos.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClimaAppCoroutineTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WeatherScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * WeatherScreen es un Composable que representa la interfaz de usuario.
 * Observa el estado del ViewModel y reacciona a los cambios.
 */
@Composable
fun WeatherScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel = viewModel() // Inyección simple del ViewModel
) {
    // Obtenemos el estado actual del ViewModel
    val state = viewModel.uiState

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mostramos el resultado (Clima o mensaje inicial)
        Text(
            text = state.weatherResult,
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Botón para iniciar la consulta
        Button(
            onClick = { viewModel.consultarClima() },
            enabled = !state.isLoading // Se deshabilita durante la carga
        ) {
            if (state.isLoading) {
                // Indicador visual de progreso
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(text = "Consultar Clima")
        }
    }
}

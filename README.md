# ClimaAppCoroutine 🌦️

Aplicación educativa para exposición universitaria sobre **Kotlin Coroutines** y arquitectura **MVVM** en Android.

## 🎯 Objetivo
El propósito de esta aplicación es demostrar cómo manejar tareas asíncronas (como una consulta a internet)
sin bloquear la interfaz de usuario, utilizando un flujo de hilos optimizado.

## 🛠️ Tecnologías Utilizadas
- **Jetpack Compose**: Para la interfaz de usuario moderna.
- **Kotlin Coroutines**: Para la programación asíncrona y manejo de hilos.
- **ViewModel**: Para gestionar el estado de la pantalla y separar la lógica de la UI.
- **Repository Pattern**: Para la abstracción de la fuente de datos.

## 🚀 Conceptos Clave de la Exposición
- **Dispatchers.IO**: Usado en el `WeatherRepository` para simular la descarga de datos sin trabar la App.
- **Dispatchers.Main**: Usado automáticamente al regresar al `ViewModel` para actualizar el estado y recomponer la vista.
- **Suspensión**: Uso de `delay(3000)` para simular latencia de red de forma eficiente.

---

## 📝 Bitácora de Consultas (Prompts)
Durante el desarrollo, se utilizaron herramientas de IA para resolver dudas técnicas puntuales:

### Prompt 1: 
> "Hola chat, estoy haciendo una App de clima con Jetpack Compose y MVVM. Eres senior en programacion mobile Necesito que al pulsar un botón mi ViewModel
> dispare una corrutina que cambie un estado a 'Cargando', espere 3 segundos y luego actualice el clima.
> ¿Cómo puedo usar `viewModelScope` de forma correcta para que la UI no se bloquee?"

### Prompt 2: Error de Configuración de AndroidX
> "Chat, me sale el error `app:debugRuntimeClasspath contains AndroidX dependencies. ¿Qué debo agregar en el archivo
 > `gradle.properties` 
> para solucionar este conflicto de dependencias?"

package fr.snowcamp.meteo.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.snowcamp.meteo.api.WeatherRepository
import fr.snowcamp.meteo.api.model.MeteoForecast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Represents the state of the Meteo Screen.
 */
sealed interface MeteoScreenState {
    data class Success(
        val city: String,
        val forecast: MeteoForecast = MeteoForecast.empty()
    ) : MeteoScreenState

    data object Loading : MeteoScreenState
}

/**
 * The class to manage the state of the Meteo Screen.
 */
class MeteoScreenViewModel(
    private val weatherRepository: WeatherRepository
) : ViewModel() {


    fun updateCityName(city: String) {

    }

    fun refreshMeteo() {

    }
}


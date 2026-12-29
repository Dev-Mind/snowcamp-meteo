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
    private val _screenState = MutableStateFlow<MeteoScreenState>(MeteoScreenState.Loading)
    val screenState = _screenState.asStateFlow()


    fun updateCityName(city: String) {
        viewModelScope.launch {
            _screenState.emit(MeteoScreenState.Success(city))
        }
    }

    fun refreshMeteo() {
        viewModelScope.launch {
            when(val currentState = _screenState.value) {
                is MeteoScreenState.Success -> {
                    val forecast = weatherRepository.getWeather(currentState.city)
                    _screenState.emit(currentState.copy(forecast = forecast))
                }
                is MeteoScreenState.Loading -> {
                    // Do nothing, as we don't have a city to fetch the weather for.
                }
            }
        }
    }
}


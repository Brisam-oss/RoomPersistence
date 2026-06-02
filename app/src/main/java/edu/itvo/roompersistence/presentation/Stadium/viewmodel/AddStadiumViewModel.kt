package edu.itvo.roompersistence.presentation.Stadium.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.roompersistence.domain.model.Stadium
import edu.itvo.roompersistence.domain.usecase.StadiumUseCases
import edu.itvo.roompersistence.presentation.Stadium.event.AddStadiumEvent
import edu.itvo.roompersistence.presentation.Stadium.event.AddStadiumUiEvent
import edu.itvo.roompersistence.presentation.Stadium.state.AddStadiumUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddStadiumViewModel @Inject constructor(
    private val useCases: StadiumUseCases
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddStadiumUiState())
    val uiState = _uiState.asStateFlow()
    private val _uiEvent = Channel<AddStadiumUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()
    fun onEvent(event: AddStadiumEvent) {
        when (event) {
            is AddStadiumEvent.OnNameChanged -> {
                _uiState.update { it.copy(name = event.value) }
            }
            is AddStadiumEvent.OnCityChanged -> {
                _uiState.update { it.copy(city = event.value) }
            }
            is AddStadiumEvent.OnCountryChanged -> {
                _uiState.update { it.copy(country = event.value) }
            }
            is AddStadiumEvent.OnCapacityChanged -> {
                _uiState.update { it.copy(capacity = event.value) }
            }
            is AddStadiumEvent.OnPhotoSelected -> {
                _uiState.update { it.copy(photoUri = event.value) }
            }
            AddStadiumEvent.SaveStadium -> saveStadium()
        }
    }
    private fun saveStadium() {
        viewModelScope.launch {
            val state = uiState.value
            if (state.name.isBlank()) {
                _uiEvent.send(
                    AddStadiumUiEvent.ShowSnackbar("Stadium name is required")
                )
                return@launch
            }
            if (state.city.isBlank()) {
                _uiEvent.send(
                    AddStadiumUiEvent.ShowSnackbar("City is required")
                )
                return@launch
            }
            if (state.country.isBlank()) {
                _uiEvent.send(
                    AddStadiumUiEvent.ShowSnackbar("Country is required")
                )
                return@launch
            }
            val capacityInt = state.capacity.toIntOrNull()
            if (capacityInt == null || capacityInt <= 0) {
                _uiEvent.send(
                    AddStadiumUiEvent.ShowSnackbar("Please enter a valid capacity")
                )
                return@launch
            }
            useCases.addStadium(
                Stadium(
                    name     = state.name,
                    city     = state.city,
                    country  = state.country,
                    capacity = capacityInt,
                    photo    = state.photoUri
                )
            )
            _uiEvent.send(
                AddStadiumUiEvent.ShowSnackbar(
                    message      = "Stadium saved successfully",
                    navigateBack = true
                )
            )
        }
    }
}

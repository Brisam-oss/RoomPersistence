package edu.itvo.roompersistence.presentation.player.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.roompersistence.domain.model.Stadium
import edu.itvo.roompersistence.domain.usecase.StadiumUseCases
import edu.itvo.roompersistence.presentation.player.event.StadiumListEvent
import edu.itvo.roompersistence.presentation.player.state.StadiumListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StadiumListViewModel @Inject constructor(
    private val useCases: StadiumUseCases
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(StadiumListUiState())

    val uiState =
        _uiState.asStateFlow()

    init {
        observeStadiums()
    }

    /*
    =========================================
    EVENTS
    =========================================
     */

    fun onEvent(event: StadiumListEvent) {

        when (event) {

            is StadiumListEvent.DeleteStadium -> {
                deleteStadium(event.stadium)
            }
        }
    }

    /*
    =========================================
    OBSERVE STADIUMS
    =========================================
     */

    private fun observeStadiums() {

        useCases
            .getStadiums()
            .onEach { stadiums ->

                _uiState.update {
                    it.copy(stadiums = stadiums)
                }
            }
            .launchIn(viewModelScope)
    }

    /*
    =========================================
    DELETE STADIUM
    =========================================
     */

    private fun deleteStadium(stadium: Stadium) {

        viewModelScope.launch {
            useCases.deleteStadium(stadium)
        }
    }
}

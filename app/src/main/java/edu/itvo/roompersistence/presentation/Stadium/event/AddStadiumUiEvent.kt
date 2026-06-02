package edu.itvo.roompersistence.presentation.Stadium.event

interface AddStadiumUiEvent {
    data class ShowSnackbar(
        val message: String,
        val navigateBack: Boolean = false
    ) : AddStadiumUiEvent
}
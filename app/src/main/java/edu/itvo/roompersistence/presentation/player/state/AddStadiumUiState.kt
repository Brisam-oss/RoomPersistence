package edu.itvo.roompersistence.presentation.player.state


data class AddStadiumUiState(

    val name: String = "",

    val city: String = "",

    val country: String = "",

    val capacity: String = "",

    val photoUri: String? = null,

    val isLoading: Boolean = false,

    val errorMessage: String? = null
)

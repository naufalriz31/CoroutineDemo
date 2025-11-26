package com.example.coroutinedemo.ui.theme.main

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coroutinedemo.data.FakeRepository
import kotlinx.coroutines.launch

data class MainUiState(
    val message: String = "Tap the button to load a message.",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class MainViewModel(
    private val repository: FakeRepository = FakeRepository()
) : ViewModel() {

    var uiState by mutableStateOf(MainUiState())
        private set

    fun loadMessage() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val result = repository.fetchWelcomeMessage()

                uiState = uiState.copy(
                    message = result,
                    isLoading = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    errorMessage = "Something went wrong. Please try again.",
                    isLoading = false
                )
            }
        }
    }
}

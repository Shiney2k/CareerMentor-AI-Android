package com.shaini.careermentorai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaini.careermentorai.data.repository.CareerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repo: CareerRepository
) : ViewModel() {

    private val _response = MutableStateFlow("")
    val response: StateFlow<String> = _response

    fun ask(prompt: String, apiKey: String) {
        viewModelScope.launch {
            _response.value = "Thinking..."
            try {
                _response.value = repo.getAdvice(prompt, apiKey)
            } catch (e: Exception) {
                _response.value = "Error: ${e.message}"
            }
        }
    }
}
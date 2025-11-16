package com.example.viewmodel.viewmodel

import AIRequest
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


class AIViewModel : ViewModel() {

    private val _response = mutableStateOf("Waiting for AI response...")
    val response: State<String> = _response

    fun sendMessage(userMessage: String) {
        viewModelScope.launch {
            try {
                val request = AIRequest(prompt = userMessage)
                val call = ApiClient.service.generateText(request)
                val result = call.execute()  // synchronous call for simplicity

                if (result.isSuccessful) {
                    val aiText = result.body()?.candidates?.firstOrNull()?.content
                    _response.value = aiText ?: "No response from AI"
                } else {
                    _response.value = "Error: ${result.code()} ${result.message()}"
                }

            } catch (e: Exception) {
                _response.value = "Exception: ${e.message}"
            }
        }
    }
}


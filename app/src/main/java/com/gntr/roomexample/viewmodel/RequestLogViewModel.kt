package com.gntr.roomexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gntr.roomexample.data.local.entity.RequestLog
import com.gntr.roomexample.data.repository.ApiKeyRepository
import com.gntr.roomexample.data.repository.RequestLogRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RequestLogViewModel(
    private val repository: RequestLogRepository,
    private val apiKeyRepository: ApiKeyRepository
) : ViewModel() {

    val logs: StateFlow<List<RequestLog>> = repository.allLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val currentApiKey: StateFlow<String> = apiKeyRepository.apiKey
        .map { it ?: "" }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )

    fun saveApiKey(key: String) {
        viewModelScope.launch {
            apiKeyRepository.saveApiKey(key)
        }
    }

    fun addLog(apiKey: String, endpoint: String, isSuccess: Boolean, response: String) {
        viewModelScope.launch {
            repository.insertLog(
                RequestLog(
                    apiKey = apiKey,
                    endpoint = endpoint,
                    isSuccess = isSuccess,
                    response = response
                )
            )
        }
    }

    class Factory(
        private val repository: RequestLogRepository,
        private val apiKeyRepository: ApiKeyRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(RequestLogViewModel::class.java)) {
                return RequestLogViewModel(repository, apiKeyRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
package com.gntr.roomexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gntr.roomexample.data.local.entity.RequestLog
import com.gntr.roomexample.data.repository.RequestLogRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RequestLogViewModel(
    private val repository: RequestLogRepository
) : ViewModel() {

    val logs: StateFlow<List<RequestLog>> = repository.allLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addLog(endpoint: String, isSuccess: Boolean, response: String) {
        viewModelScope.launch {
            repository.insertLog(
                RequestLog(
                    endpoint = endpoint,
                    isSuccess = isSuccess,
                    response = response
                )
            )
        }
    }

    class Factory(private val repository: RequestLogRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(RequestLogViewModel::class.java)) {
                return RequestLogViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
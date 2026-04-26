package com.lightweave.link.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lightweave.link.data.AppRepository
import com.lightweave.link.model.Environment
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppDetailViewModel(
    private val packageId: String,
    private val repository: AppRepository,
) : ViewModel() {

    val environment: StateFlow<Environment> = repository.observeEnvironment(packageId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), Environment.Production)

    private val _isApplying = MutableStateFlow(false)
    val isApplying: StateFlow<Boolean> = _isApplying.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun setEnvironment(env: Environment) {
        if (_isApplying.value) return
        viewModelScope.launch {
            _isApplying.value = true
            _error.value = null
            try {
                repository.setEnvironment(packageId, env)
            } catch (e: Exception) {
                _error.value = "Failed to apply: ${e.message}"
            } finally {
                _isApplying.value = false
            }
        }
    }
}

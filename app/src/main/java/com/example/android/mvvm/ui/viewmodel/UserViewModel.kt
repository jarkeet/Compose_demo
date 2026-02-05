package com.example.android.mvvm.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android.mvvm.data.repository.UserRepository
import com.example.android.mvvm.ui.state.UserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    init {
        fetchUser(1) // Default user ID
    }

    fun fetchUser(userId: Long) {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            repository.getUser(userId).collect { result ->
                result.fold(
                    onSuccess = { user ->
                        _uiState.value = UserUiState.Success(user)
                    },
                    onFailure = { error ->
                        _uiState.value = UserUiState.Error(error.message ?: "Unknown Error")
                    }
                )
            }
        }
    }
}

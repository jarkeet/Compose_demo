package com.example.android.mvvm.ui.state

import com.example.android.mvvm.data.model.User

sealed interface UserUiState {
    data object Loading : UserUiState
    data class Success(val user: User) : UserUiState
    data class Error(val message: String) : UserUiState
}

package com.example.userlistretrofitapi.presentation.state

import com.example.userlistretrofitapi.domain.model.User

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}
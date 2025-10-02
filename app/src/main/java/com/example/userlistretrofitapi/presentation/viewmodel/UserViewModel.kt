package com.example.userlistretrofitapi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userlistretrofitapi.domain.usecase.GetUserUseCase
import com.example.userlistretrofitapi.presentation.state.UserUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    init {
        fetchUser()
    }

    private fun fetchUser(){
        viewModelScope.launch {
            try {
                val users = getUserUseCase()
                _uiState.value = UserUiState.Success(users)
            }catch (e: Exception){
                _uiState.value = UserUiState.Error("Gagal memuat data : ${e.message}")
            }
        }
    }
}
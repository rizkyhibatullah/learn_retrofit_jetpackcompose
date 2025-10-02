package com.example.userlistretrofitapi.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.userlistretrofitapi.presentation.viewmodel.UserViewModel
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.userlistretrofitapi.presentation.state.UserUiState


@Composable
fun UserListScreen (viewModel: UserViewModel = hiltViewModel()) {
    val state = viewModel.uiState.collectAsState()

    when(val uiState = state.value){
        is UserUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                CircularProgressIndicator()
            }
        }
        is UserUiState.Success -> {
            LazyColumn {
                items(uiState.users){
                    UserItem(user = it)
                }
            }
        }
        is UserUiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                Text(uiState.message, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
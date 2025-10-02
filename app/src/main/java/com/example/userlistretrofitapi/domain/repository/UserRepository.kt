package com.example.userlistretrofitapi.domain.repository

import com.example.userlistretrofitapi.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}
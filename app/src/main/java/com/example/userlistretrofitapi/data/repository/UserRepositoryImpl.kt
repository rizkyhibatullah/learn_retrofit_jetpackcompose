package com.example.userlistretrofitapi.data.repository

import com.example.userlistretrofitapi.data.remote.ApiService
import com.example.userlistretrofitapi.domain.model.User
import com.example.userlistretrofitapi.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: ApiService
) : UserRepository {
    override suspend fun getUsers(): List<User> {
        return api.getUsers()
    }
}
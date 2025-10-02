package com.example.userlistretrofitapi.domain.usecase

import com.example.userlistretrofitapi.domain.model.User
import com.example.userlistretrofitapi.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke() : List<User> = repository.getUsers()
}
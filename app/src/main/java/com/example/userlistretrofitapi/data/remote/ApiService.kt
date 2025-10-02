package com.example.userlistretrofitapi.data.remote

import com.example.userlistretrofitapi.domain.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers() : List<User>
}
package com.example.userlistretrofitapi.di

import com.example.userlistretrofitapi.data.remote.ApiService
import com.example.userlistretrofitapi.data.repository.UserRepositoryImpl
import com.example.userlistretrofitapi.domain.repository.UserRepository
import com.example.userlistretrofitapi.domain.usecase.GetUserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.SerialInfo
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    private val BASE_URL = "https://jsonplaceholder.typicode.com/"

    @Provides
    @Singleton
    fun providesApiService() : ApiService =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    @Provides
    @Singleton
    fun provideUserRepository(api: ApiService) : UserRepository{
        return UserRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun provideGetUserUseCase(repository: UserRepository) : GetUserUseCase {
        return GetUserUseCase(repository)
    }
}
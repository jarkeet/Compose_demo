package com.example.android.mvvm.data.network

import com.example.android.mvvm.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("users/{userId}")
    suspend fun getUser(@Path("userId") userId: Long): User
}

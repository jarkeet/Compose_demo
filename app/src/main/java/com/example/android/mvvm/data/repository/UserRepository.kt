package com.example.android.mvvm.data.repository

import com.example.android.mvvm.data.model.User
import com.example.android.mvvm.data.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class UserRepository(private val apiService: ApiService) {

    // Simple fetch using Coroutines Flow
    fun getUser(userId: Long): Flow<Result<User>> = flow {
        try {
            val user = apiService.getUser(userId)
            emit(Result.success(user))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }.flowOn(Dispatchers.IO)
}

package com.example.randomusergenerator.data.repository

import com.example.randomusergenerator.data.model.User

interface UserRepository {
    suspend fun getRandomUser(): User
    suspend fun getUsers(count: Int = 10): List<User>
    suspend fun saveLastUser(user: User)
    fun observeLastUser(): kotlinx.coroutines.flow.Flow<User?>
}
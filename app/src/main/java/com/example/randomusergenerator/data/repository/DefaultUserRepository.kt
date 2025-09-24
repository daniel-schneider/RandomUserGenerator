package com.example.randomusergenerator.data.repository

import com.example.randomusergenerator.data.local.LocalDataSource
import com.example.randomusergenerator.data.model.User
import com.example.randomusergenerator.data.model.dto.toDomain
import com.example.randomusergenerator.data.remote.RandomUserService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DefaultUserRepository @Inject constructor(
    private val service: RandomUserService,
    private val local: LocalDataSource
) : UserRepository {
    override suspend fun getRandomUser(): User {
        val response = service.getRandomUser()
        return response.results.first().toDomain()
    }

    override suspend fun getUsers(count: Int): List<User> {
        val response = service.getUsers(count)
        return response.results.map { it.toDomain() }
    }

    override suspend fun saveLastUser(user: User) {
        local.saveLastUser(user)
    }

    override fun observeLastUser() = local.observeLastUser();


}
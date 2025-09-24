package com.example.randomusergenerator.data.remote

import com.example.randomusergenerator.data.model.dto.RandomUserResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RandomUserService {

    // GET https://randomuser.me/api/
    @GET("api/")
    suspend fun getRandomUser(): RandomUserResponse

    // GET https://randomuser.me/api/?results=10
    @GET("api/")
    suspend fun getUsers(@Query("results") count: Int = 10): RandomUserResponse

}
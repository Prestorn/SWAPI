package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.PeopleResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PeopleService {

    @GET("/people/{page}")
    suspend fun getAllPeople(
        @Path("page") page: Int
    ): Response<PeopleResponse>
}
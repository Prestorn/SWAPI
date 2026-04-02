package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.PlanetResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PlanetService {

    @GET("/planets/{page}")
    suspend fun getAllPlanets(
        @Path("page") page: Int
    ): Response<PlanetResponse>
}
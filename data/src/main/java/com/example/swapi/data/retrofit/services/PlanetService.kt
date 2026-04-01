package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.PlanetResponse
import retrofit2.Response
import retrofit2.http.GET

interface PlanetService {

    @GET("/planets/")
    suspend fun getAllPlanets(): Response<List<PlanetResponse>>
}
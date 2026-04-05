package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.PlanetResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PlanetService {

    @GET("planets/")
    suspend fun getAllPlanets(@Query("page") page: Int): Response<PlanetResponse>
}
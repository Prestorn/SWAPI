package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.SpeciesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SpeciesService {

    @GET("species/")
    suspend fun getAllSpecies(@Query("page") page: Int): Response<SpeciesResponse>
}
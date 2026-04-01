package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.SpeciesResponse
import retrofit2.Response
import retrofit2.http.GET

interface SpeciesService {

    @GET("/species/")
    suspend fun getAllSpecies(): Response<SpeciesResponse>
}
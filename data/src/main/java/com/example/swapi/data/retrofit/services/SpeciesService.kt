package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.SpeciesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface SpeciesService {

    @GET("/species/{page}")
    suspend fun getAllSpecies(
        @Path("page") page: Int
    ): Response<SpeciesResponse>
}
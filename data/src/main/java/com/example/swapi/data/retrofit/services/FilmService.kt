package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.FilmResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface FilmService {

    @GET("/films/{page}")
    suspend fun getAllFilms(
        @Path("page") page: Int
    ): Response<FilmResponse>
}
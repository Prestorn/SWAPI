package com.example.swapi.data.retrofit.services

import com.example.swapi.data.retrofit.models.FilmResponse
import retrofit2.Response
import retrofit2.http.GET

interface FilmService {

    @GET("/films/")
    suspend fun getAllFilms(): Response<List<FilmResponse>>
}
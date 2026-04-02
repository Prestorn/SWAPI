package com.example.swapi.data.retrofit

import com.example.swapi.data.retrofit.services.FilmService
import com.example.swapi.data.retrofit.services.PeopleService
import com.example.swapi.data.retrofit.services.PlanetService
import com.example.swapi.data.retrofit.services.SpeciesService
import javax.inject.Inject

abstract class RemoteDataSource @Inject constructor(
    private val filmService: FilmService,
    private val peopleService: PeopleService,
    private val planetSource: PlanetService,
    private val speciesService: SpeciesService
) {
    suspend fun getAllFilms(page: Int) = filmService.getAllFilms(page)
    suspend fun getAllPeople(page: Int) = peopleService.getAllPeople(page)
    suspend fun getAllPlanets(page: Int) = planetSource.getAllPlanets(page)
    suspend fun getAllSpecies(page: Int) = speciesService.getAllSpecies(page)
}
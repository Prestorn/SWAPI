package com.example.swapi.data

import com.example.swapi.data.retrofit.RemoteDataSource
import com.example.swapi.data.retrofit.models.FilmResponse
import com.example.swapi.data.retrofit.models.PeopleResponse
import com.example.swapi.data.retrofit.models.PlanetResponse
import com.example.swapi.data.retrofit.models.SpeciesResponse
import com.example.swapi.data.retrofit.utils.BaseApiResponse
import com.example.swapi.data.retrofit.utils.NetworkResult
import com.example.swapi.data.storage.AppDb
import com.example.swapi.data.storage.entities.Character
import com.example.swapi.data.storage.entities.CharacterInFilm
import com.example.swapi.data.storage.entities.Film
import com.example.swapi.data.storage.entities.Planet
import com.example.swapi.data.storage.entities.Species
import com.example.swapi.domain.CharacterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import com.example.swapi.domain.models.Character as DomainCharacter

private const val MAX_SERVER_REQUESTS = 5

class CharacterRepositoryImpl @Inject constructor(
    private val localDataSource: AppDb,
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse(), CharacterRepository {

    override fun getCharactersList(): Flow<List<DomainCharacter>> =
        localDataSource.characterDao().getAllCharacters().map { list ->
            list.map { it.mapToDomain() }
        }

    override suspend fun <T> updateData(): T {
        return coroutineScope {
            val filmsResponse = async { updateFilms() }
            val planetsResponse = async { updatePlanets() }
            val speciesResponse = async { updateSpecies() }
            val charactersResponse = async { updateCharacters() }

            val filmsResult = filmsResponse.await() is NetworkResult.Success
            val planetsResult = planetsResponse.await() is NetworkResult.Success
            val speciesResult = speciesResponse.await() is NetworkResult.Success
            val charactersResult = charactersResponse.await() is NetworkResult.Success

            if (charactersResult && planetsResult && speciesResult && filmsResult) {
                NetworkResult.Success<Unit>(data = null) as T
            } else {
                NetworkResult.Error<Unit>(message = "Error updating data") as T
            }
        }

    }

    private suspend fun updateCharacters(): NetworkResult<Unit> {
        var page = 1
        do {
            var result = safeApiCall { remoteDataSource.getAllPeople(page) }
            var requests = 1

            while (result !is NetworkResult.Success) {
                if (requests == MAX_SERVER_REQUESTS) return NetworkResult.Error(
                    message = if (result is NetworkResult.Error) result.message else "Unknown error"
                )
                result = safeApiCall { remoteDataSource.getAllPeople(page) }
                requests++
            }
            localDataSource.characterDao().upsertCharacter(
                characters = result.data!!.results.map { it.mapToDb() }
            )
            result.data.results.forEach { character ->
                val characterId = extractIdFromUrl(character.url)
                val films = mutableListOf<CharacterInFilm>()
                character.films.forEach { filmUrl ->
                    films.add(CharacterInFilm(characterId, extractIdFromUrl(filmUrl)))
                }
                localDataSource.characterInFilmDao().insertCharacterInFilm(films)
            }
            if (result.data.next != null) page++ else page = -1

        } while (page != -1)

        return NetworkResult.Success(data = null)
    }

    private suspend fun updatePlanets(): NetworkResult<Unit> {
        var page = 1
        do {
            var result = safeApiCall { remoteDataSource.getAllPlanets(page) }
            var requests = 1

            while (result !is NetworkResult.Success) {
                if (requests == MAX_SERVER_REQUESTS) return NetworkResult.Error(
                    message = if (result is NetworkResult.Error) result.message else "Unknown error"
                )
                result = safeApiCall { remoteDataSource.getAllPlanets(page) }
                requests++
            }

            localDataSource.planetDao().upsertPlanets(
                planets = result.data!!.results.map { it.mapToDb() }
            )

            if (result.data.next != null) page++ else page = -1

        } while (page != -1)

        return NetworkResult.Success(data = null)
    }

    private suspend fun updateSpecies(): NetworkResult<Unit> {
        var page = 1
        do {
            var result = safeApiCall { remoteDataSource.getAllSpecies(page) }
            var requests = 1

            while (result !is NetworkResult.Success) {
                if (requests == MAX_SERVER_REQUESTS) return NetworkResult.Error(
                    message = if (result is NetworkResult.Error) result.message else "Unknown error"
                )
                result = safeApiCall { remoteDataSource.getAllSpecies(page) }
                requests++
            }

            localDataSource.speciesDao().upsertSpecies(
                species = result.data!!.results.map { it.mapToDb() }
            )

            if (result.data.next != null) page++ else page = -1

        } while (page != -1)

        return NetworkResult.Success(data = null)
    }

    private suspend fun updateFilms(): NetworkResult<Unit> {
        var page = 1
        do {
            var result = safeApiCall { remoteDataSource.getAllFilms(page) }
            var requests = 1

            while (result !is NetworkResult.Success) {
                if (requests == MAX_SERVER_REQUESTS) return NetworkResult.Error(
                    message = if (result is NetworkResult.Error) result.message else "Unknown error"
                )
                result = safeApiCall { remoteDataSource.getAllFilms(page) }
                requests++
            }

            localDataSource.filmDao().upsertFilms(
                films = result.data!!.results.map { it.mapToDb() }
            )

            if (result.data.next != null) page++ else page = -1

        } while (page != -1)

        return NetworkResult.Success(data = null)
    }

    override fun getCharacterDetails(id: Long): Flow<DomainCharacter> = combine(
        localDataSource.characterDao().getCharacterById(id),
        localDataSource.planetDao().getPlanetByCharacterId(id),
        localDataSource.characterInFilmDao().getAllFilmsWithCharacterById(id).map { it },
        localDataSource.speciesDao().getSpeciesByCharacterId(id)
    ) { character, homeworld, films, species ->
        DomainCharacter(
            id = character.id,
            name = character.name,
            height = character.height,
            mass = character.mass,
            hairColor = character.hairColor,
            skinColor = character.skinColor,
            eyeColor = character.eyeColor,
            birthYear = character.birthYear,
            gender = character.gender,
            homeworld = homeworld?.name.orEmpty(),
            species = species?.name.orEmpty(),
            films = films.map { film ->
                DomainCharacter.Film(
                    title = film.title,
                    description = film.description
                )
            }
        )
    }.flowOn(Dispatchers.IO)


    private fun Character.mapToDomain(): DomainCharacter = DomainCharacter(
        id = this.id,
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = "",
        eyeColor = this.eyeColor,
        birthYear = "",
        gender = "",
        homeworld = "",
        species = "",
        films = emptyList()
    )

    private fun PeopleResponse.People.mapToDb(): Character = Character(
        id = extractIdFromUrl(this.url),
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = this.skinColor,
        eyeColor = this.eyeColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeworldId = extractIdFromUrl(this.homeworld),
        speciesId = if (this.species.isEmpty()) 1L else extractIdFromUrl(this.species[0])
    )
    
    private fun PlanetResponse.Planet.mapToDb(): Planet = Planet(
        id = extractIdFromUrl(this.url),
        name = this.name
    )
    
    private fun FilmResponse.Film.mapToDb(): Film = Film(
        id = extractIdFromUrl(this.url),
        title = this.title,
        description = this.openingCrawl
    )

    private fun SpeciesResponse.Species.mapToDb(): Species = Species(
        id = extractIdFromUrl(this.url),
        name = this.name
    )

    private fun extractIdFromUrl(url: String): Long {
        for (i in url.length - 2 downTo 0) {
            if (url[i] == '/') {
                return url.substring(i + 1, url.length - 1).toLong()
            }
        }
        return -1
    }
}
package guzman.alberto.rickandmorty.api

import guzman.alberto.rickandmorty.models.ListaPersonajes
import guzman.alberto.rickandmorty.utils.Constants.CHARACTER_ENDPOINT
import retrofit2.http.GET

interface PersonajesApi {

    @GET(CHARACTER_ENDPOINT)
    suspend fun getPersonajes(): ListaPersonajes
}
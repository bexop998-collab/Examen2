package guzman.alberto.rickandmorty.repository

import guzman.alberto.rickandmorty.api.PersonajesApi
import guzman.alberto.rickandmorty.models.ListaPersonajes
import javax.inject.Inject

class PersonajesRepository @Inject constructor(
    private val api: PersonajesApi
) {
    suspend fun getPersonajes(): ListaPersonajes {
        return api.getPersonajes()
    }
}
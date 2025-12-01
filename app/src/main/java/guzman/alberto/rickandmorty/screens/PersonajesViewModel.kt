package guzman.alberto.rickandmorty.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import guzman.alberto.rickandmorty.models.Personaje
import guzman.alberto.rickandmorty.repository.PersonajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PersonajesViewModel @Inject constructor(
    private val repo: PersonajesRepository
) : ViewModel() {

    private val _state = MutableStateFlow<List<Personaje>>(emptyList())
    val state: StateFlow<List<Personaje>> = _state

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            try {
                val response = repo.getPersonajes()
                _state.value = response.results
            } catch (e: Exception) {
                println("Error al cargar personajes: ${e.message}")
            }
        }
    }
}
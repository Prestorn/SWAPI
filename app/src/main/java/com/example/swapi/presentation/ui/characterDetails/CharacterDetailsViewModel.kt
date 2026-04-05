package com.example.swapi.presentation.ui.characterDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swapi.domain.models.Character
import com.example.swapi.domain.usecases.GetCharacterDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    private val getCharactersDetailsUseCase: GetCharacterDetailsUseCase
) : ViewModel() {

    private val _characterDetails = MutableStateFlow<Character?>(null)
    val characterDetails = _characterDetails.asStateFlow()

    fun getCharacterDetails(characterId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            getCharactersDetailsUseCase(characterId).collect { character ->
                _characterDetails.emit(character)
            }
        }
    }
}
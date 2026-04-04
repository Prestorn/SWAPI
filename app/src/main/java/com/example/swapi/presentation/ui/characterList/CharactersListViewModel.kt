package com.example.swapi.presentation.ui.characterList

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swapi.domain.models.Character
import com.example.swapi.domain.usecases.GetCharacterDetailsUseCase
import com.example.swapi.domain.usecases.GetCharactersListUseCase
import com.example.swapi.domain.usecases.UpdateDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    getCharactersListUseCase: GetCharactersListUseCase,
    private val updateDataUseCase: UpdateDataUseCase
) : ViewModel() {

    val charactersList = getCharactersListUseCase()

    init {
        viewModelScope.launch { updateDataUseCase() }
    }
}
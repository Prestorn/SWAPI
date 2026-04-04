package com.example.swapi.presentation.ui.characterList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swapi.data.retrofit.utils.NetworkResult
import com.example.swapi.domain.usecases.GetCharactersListUseCase
import com.example.swapi.domain.usecases.UpdateDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    getCharactersListUseCase: GetCharactersListUseCase,
    private val updateDataUseCase: UpdateDataUseCase
) : ViewModel() {

    val charactersList = getCharactersListUseCase()
    private val _updateState : MutableStateFlow<NetworkResult<Unit>> =
        MutableStateFlow(NetworkResult.Success(
            data = null
    ))
    val updateState: StateFlow<NetworkResult<Unit>> = _updateState

    init {
        updateData()
    }

    fun updateData() {
        _updateState.value = NetworkResult.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            _updateState.value = updateDataUseCase()
            if (_updateState.value !is NetworkResult.Success) {
                delay(5000L)
                _updateState.value = NetworkResult.Success(data = null)
            }
        }
    }
}
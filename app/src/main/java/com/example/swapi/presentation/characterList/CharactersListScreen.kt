package com.example.swapi.presentation.characterList

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.swapi.domain.models.Character

@Composable
fun CharactersListScreen(
    viewModel: CharactersListViewModel
) {
    val charactersList = viewModel.charactersList.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )
    CharactersListScreenContent(
        characters = charactersList.value
    )
}

@Composable
private fun CharactersListScreenContent(
    characters: List<Character>
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Characters List Screen")
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun CharactersListScreenPreview() {

    Scaffold { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            CharactersListScreenContent(
                characters = emptyList()
            )
        }
    }
}
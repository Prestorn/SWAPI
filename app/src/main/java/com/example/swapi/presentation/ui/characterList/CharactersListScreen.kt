package com.example.swapi.presentation.ui.characterList

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.swapi.data.retrofit.utils.NetworkResult
import com.example.swapi.domain.models.Character
import com.example.swapi.presentation.ui.utils.BaseListItem
import com.example.swapi.ui.theme.ListItemBackgroundColor
import com.example.swapi.ui.theme.MainLabelColor

@Composable
fun CharactersListScreen(
    viewModel: CharactersListViewModel,
    onListItemClicked: (Long) -> Unit
) {
    val charactersList = viewModel.charactersList.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )
    val updateState = viewModel.updateState.collectAsStateWithLifecycle()
    CharactersListScreenContent(
        characters = charactersList.value,
        updateResult = updateState.value,
        onRefresh = viewModel::updateData,
        onListItemClicked = onListItemClicked
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CharactersListScreenContent(
    characters: List<Character>,
    updateResult: NetworkResult<Unit>,
    onRefresh: () -> Unit,
    onListItemClicked: (Long) -> Unit
) {
    val isRefreshing = updateResult is NetworkResult.Loading

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Star Wars Characters",
            color = MainLabelColor,
            fontWeight = FontWeight.Medium,
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Card(
            modifier = Modifier.padding(top = 20.dp).fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = ListItemBackgroundColor),
            border = BorderStroke(1.dp, MainLabelColor)
        ) {
            Text(
                text = "Search characters...",
                modifier = Modifier.padding(10.dp)
            )
        }

        if (characters.isEmpty()) {
            Text(text ="No characters found", modifier = Modifier.padding(top = 10.dp))
        } else {
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.padding(top = 10.dp)
            ) {
                LazyColumn {
                    items(items = characters) { character ->
                        CharacterListItem(
                            character = character,
                            onItemClicked = onListItemClicked
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterListItem(
    character: Character,
    onItemClicked: (Long) -> Unit
) {
    val text = "Height: ${character.height} cm, " +
            "Mass: ${character.mass} kg, " +
            "Hair: ${character.hairColor}, " +
            "Eyes: ${character.eyeColor}"
    Box(
        modifier = Modifier.clickable { onItemClicked(character.id) }
    ) {
        BaseListItem(
            label = character.name,
            text = text,
            labelColor = MainLabelColor,
            labelWeight = FontWeight.Normal
        )
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun CharactersListScreenPreview() {
    Scaffold { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            CharactersListScreenContent(
                characters = listOf(
                    Character(
                        id = -1,
                        name = "Luke Skywalker",
                        height = "172",
                        mass = "77",
                        hairColor = "blond",
                        skinColor = "",
                        eyeColor = "blue",
                        birthYear = "",
                        gender = "",
                        homeworld = "",
                        species = "",
                        films = emptyList()
                    ),
                    Character(
                        id = -1,
                        name = "C-3PO",
                        height = "167",
                        mass = "75",
                        hairColor = "n/a",
                        skinColor = "",
                        eyeColor = "yellow",
                        birthYear = "",
                        gender = "",
                        homeworld = "",
                        species = "",
                        films = emptyList()
                    ),
                    Character(
                        id = -1,
                        name = "R2-D2",
                        height = "96",
                        mass = "32",
                        hairColor = "n/a",
                        skinColor = "",
                        eyeColor = "red",
                        birthYear = "",
                        gender = "",
                        homeworld = "",
                        species = "",
                        films = emptyList()
                    ),
                ),
                updateResult = NetworkResult.Success(null),
                onRefresh = {},
                onListItemClicked = {}
            )
        }
    }
}
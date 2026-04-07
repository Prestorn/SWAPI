package com.example.swapi.presentation.ui.characterList

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.swapi.data.retrofit.utils.NetworkResult
import com.example.swapi.domain.models.Character
import com.example.swapi.presentation.ui.utils.BaseListItem
import com.example.swapi.presentation.ui.theme.MainLabelColorLight
import com.example.swapi.presentation.ui.theme.SWAPITheme

@Composable
fun CharactersListScreen(
    viewModel: CharactersListViewModel,
    onListItemClicked: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val charactersList = viewModel.charactersList.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )
    val updateState = viewModel.updateState.collectAsStateWithLifecycle()
    CharactersListScreenContent(
        characters = charactersList.value,
        updateResult = updateState.value,
        onRefresh = viewModel::updateData,
        onListItemClicked = onListItemClicked,
        snackbarHostState = snackbarHostState
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CharactersListScreenContent(
    characters: List<Character>,
    updateResult: NetworkResult<Unit>,
    onRefresh: () -> Unit,
    onListItemClicked: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val isRefreshing = updateResult is NetworkResult.Loading
    var searchText by remember { mutableStateOf("") }

    LaunchedEffect(updateResult) {
        when (updateResult) {
            is NetworkResult.Success -> {
                snackbarHostState.showSnackbar(
                    message = "Data updated successfully",
                    duration = SnackbarDuration.Short
                )
            }

            is NetworkResult.Error -> snackbarHostState.showSnackbar(
                message = "Error updating data",
                duration = SnackbarDuration.Short
            )

            else -> {}
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Star Wars Characters",
            fontWeight = FontWeight.Medium,
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onBackground
        )

        Card(
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MainLabelColorLight),
            shape = RoundedCornerShape(30.dp)
        ) {
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 1.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedIndicatorColor = Color.Transparent,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface
                ),
                placeholder = { Text(text = "Search characters...") },
                singleLine = true,
                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        IconButton(
                            onClick = { searchText = "" }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear search text"
                            )
                        }
                    }
                }
            )
        }
        val filteredCharacters =
            characters.filter { it.name.contains(searchText, ignoreCase = true) }
        if (filteredCharacters.isEmpty()) {
            Text(text = "No characters found", modifier = Modifier.padding(top = 10.dp))
        } else {
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.padding(top = 10.dp)
            ) {
                LazyColumn {
                    items(items = filteredCharacters) { character ->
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
            labelColor = MainLabelColorLight,
            labelWeight = FontWeight.Normal
        )
    }
}

@Composable
@Preview(showSystemUi = true)
private fun CharactersListScreenPreviewLight() {
    SWAPITheme(
        darkTheme = false,
        dynamicColor = false
    ) {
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
                    onListItemClicked = {},
                    snackbarHostState = SnackbarHostState()
                )
            }
        }
    }
}

@Composable
@Preview(showSystemUi = true)
private fun CharactersListScreenPreviewDark() {
    SWAPITheme(
        darkTheme = true,
        dynamicColor = false
    ) {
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
                    onListItemClicked = {},
                    snackbarHostState = SnackbarHostState()
                )
            }
        }
    }
}

//@Composable
//@Preview(showSystemUi = true)
//private fun Test() {
//    Scaffold { paddingValues ->
//        Column(modifier = Modifier.padding(paddingValues)) {
//            SWAPITheme(
//                darkTheme = false,
//                dynamicColor = false
//            ) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .weight(1f)
//                        .background(MaterialTheme.colorScheme.background)
//                ) {
//                    Text(
//                        text = "Hello",
//                        color = MaterialTheme.colorScheme.testColor
//                    )
//                }
//            }
//
//            SWAPITheme(
//                darkTheme = true,
//                dynamicColor = false
//            ) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .weight(1f)
//                        .background(MaterialTheme.colorScheme.background)
//                ) {
//                    Text(
//                        text = "Hello",
//                        color = MaterialTheme.colorScheme.testColor
//                    )
//                }
//            }
//        }
//    }
//
//}
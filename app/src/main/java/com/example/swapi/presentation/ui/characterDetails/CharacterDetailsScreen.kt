package com.example.swapi.presentation.ui.characterDetails

import android.util.Log
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.swapi.domain.models.Character
import com.example.swapi.presentation.ui.utils.BaseListItem
import com.example.swapi.ui.theme.MainLabelColor

@Composable
fun CharacterDetailsScreen(
    characterId: Long,
    characterDetailsViewModel: CharacterDetailsViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(characterId) {
        characterDetailsViewModel.getCharacterDetails(characterId)
    }

    val character by characterDetailsViewModel.characterDetails.collectAsStateWithLifecycle(
        initialValue = null
    )
    Log.d("!!!", "CharacterDetailsScreen: $character")
    character?.let {
        CharacterDetailsScreenContent(
            character = it,
            onBack = onBack
        )
    }
}

@Composable
private fun CharacterDetailsScreenContent(
    character: Character,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        item {
            Header(label = character.name, onBack = onBack)
            Spacer(modifier = Modifier.size(20.dp))
        }
        
        item {
            Text(
                text = "Basic Information",
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        items(
            items = listOf(
                Pair("Birth Year", character.birthYear),
                Pair("Height", "${character.height}cm"),
                Pair("Mass", "${character.mass}kg"),
                Pair("Gender", character.gender),
                Pair("Homeworld", character.homeworld)
            )
        ) { (label, value) ->
            BaseListItem(
                label = label,
                text = value,
                labelColor = Color.Black,
                labelWeight = FontWeight.Normal
            )
        }

        item {
            Text(
                text = "Appearance",
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
        items(
            items = listOf(
                Pair("Species", character.species),
                Pair("Hair Color", character.hairColor),
                Pair("Skin Color", character.skinColor),
                Pair("Eye Color", character.eyeColor)
            )
        ) { (label, value) ->
            BaseListItem(
                label = label,
                text = value,
                labelColor = Color.Black,
                labelWeight = FontWeight.Normal
            )
        }

        item {
            Text(
                text = "Films",
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
        items(items = character.films) { film ->
            BaseListItem(
                label = film.title,
                text = film.description,
                labelColor = Color.Black,
                labelWeight = FontWeight.Normal
            )
        }
    }
}


@Composable
private fun Header(
    label: String,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.size(30.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = MainLabelColor,
                modifier = Modifier.size(30.dp)
            )
        }

        Text(
            text = label,
            color = MainLabelColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.size(30.dp))
    }
}

@Composable
private fun CharacterDetails(
    character: Character
) {
    Column(

    ) {
        Text(
            text = "Basic Information",
            color = Color.Black,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        LazyColumn {
            val basicItems = listOf(
                Pair("Birth Year", character.birthYear),
                Pair("Height", "${character.height}cm"),
                Pair("Mass", "${character.mass}kg"),
                Pair("Gender", character.gender),
                Pair("Homeworld", character.homeworld)
            )
            items(items = basicItems) { item ->
                BaseListItem(
                    label = item.first,
                    text = item.second,
                    labelColor = Color.Black,
                    labelWeight = FontWeight.Normal
                )
            }
        }

        Text(
            text = "Appearance",
            color = Color.Black,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp)
        )
        LazyColumn(modifier = Modifier.padding(top = 10.dp)) {
            val appearanceItems = listOf(
                Pair("Species", character.species),
                Pair("Hair Color", character.hairColor),
                Pair("Skin Color", character.skinColor),
                Pair("Eye Color", character.eyeColor)
            )
            items(items = appearanceItems) { item ->
                BaseListItem(
                    label = item.first,
                    text = item.second,
                    labelColor = Color.Black,
                    labelWeight = FontWeight.Normal
                )
            }
        }

        Text(
            text = "Films",
            color = Color.Black,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp)
        )
        LazyColumn(modifier = Modifier.padding(top = 10.dp)) {
            items(items = character.films) { film ->
                BaseListItem(
                    label = film.title,
                    text = film.description,
                    labelColor = Color.Black,
                    labelWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Composable
@Preview(showSystemUi = true)
private fun CharacterDetailsScreenPreview() {
    Scaffold { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            CharacterDetailsScreenContent(
                character = Character(
                    id = -1,
                    name = "Luke Skywalker",
                    height = "172",
                    mass = "77",
                    hairColor = "blond",
                    skinColor = "fair",
                    eyeColor = "blue",
                    birthYear = "19BBY",
                    gender = "male",
                    homeworld = "Tatooine",
                    species = "human",
                    films = listOf(
                        Character.Film(
                            title = "A New Hope",
                            description = "It is a period of civil war.\r\nRebel spaceships, striking\r\nfrom a hidden base, have won\r\ntheir first victory against\r\nthe evil Galactic Empire.\r\n\r\nDuring the battle, Rebel"
                        ),
                        Character.Film(
                            title = "The Empire Strikes Back",
                            description = "It is a dark time for the\r\nRebellion. Although the Death\r\nStar has been destroyed,\r\nImperial troops have driven the\r\nRebel forces from their hidden\r\nbase and p"
                        ),
                        Character.Film(
                            title = "Return of the Jedi",
                            description = "Luke Skywalker has returned to\r\nhis home planet of Tatooine in\r\nan attempt to rescue his\r\nfriend Han Solo from the\r\nclutches of the vile gangster\r\nJabba the Hutt.\r\n\r\nLittle"
                        )
                    )
                ),
                onBack = {},
            )
        }
    }
}
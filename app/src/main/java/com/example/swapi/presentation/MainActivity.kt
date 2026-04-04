package com.example.swapi.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.swapi.presentation.ui.characterList.CharactersListScreen
import com.example.swapi.presentation.ui.characterList.CharactersListViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val charactersListViewModel: CharactersListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold {paddingValues ->
                Box(modifier = Modifier.padding(paddingValues)) {
                    CharactersListScreen(
                        viewModel = charactersListViewModel,
                        onListItemClicked = {}
                    )
                }
            }
        }
    }
}

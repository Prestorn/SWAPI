package com.example.swapi.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.swapi.presentation.ui.characterDetails.CharacterDetailsScreen
import com.example.swapi.presentation.ui.characterDetails.CharacterDetailsViewModel
import com.example.swapi.presentation.ui.characterList.CharactersListScreen
import com.example.swapi.presentation.ui.characterList.CharactersListViewModel
import com.example.swapi.presentation.ui.utils.CHARACTER_ID
import com.example.swapi.presentation.ui.utils.Routes
import com.example.swapi.presentation.ui.theme.SWAPITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val charactersListViewModel: CharactersListViewModel by viewModels()
    private val characterDetailsViewModel: CharacterDetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SWAPITheme(
                dynamicColor = false
            ) {
                val snackbarHostState = remember { SnackbarHostState() }
                Scaffold(
                    //modifier = Modifier.background(BackgroundColor),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) { paddingValues ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Routes.CharactersList.route,
                        modifier = Modifier.padding(paddingValues)
                    ) {
                        composable(Routes.CharactersList.route) {
                            CharactersListScreen(
                                viewModel = charactersListViewModel,
                                onListItemClicked = { id ->
                                    navController.navigate(Routes.CharacterDetails.createRoute(id))
                                },
                                snackbarHostState = snackbarHostState
                            )
                        }
                        composable(
                            route =  Routes.CharacterDetails.route,
                            arguments = listOf(navArgument(CHARACTER_ID) { type = NavType.LongType })
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getLong(CHARACTER_ID) ?: -1L
                            CharacterDetailsScreen(
                                characterId = id,
                                characterDetailsViewModel = characterDetailsViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }

        }
    }
}

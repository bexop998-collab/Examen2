package guzman.alberto.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import guzman.alberto.rickandmorty.screens.PersonajeDetailScreen
import guzman.alberto.rickandmorty.screens.PersonajesScreen
import guzman.alberto.rickandmorty.ui.theme.RickAndMortyTheme

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{personajeId}"
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RickAndMortyTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Routes.HOME) {
                    composable(Routes.HOME) {
                        PersonajesScreen(navController = navController)
                    }
                    composable(
                        Routes.DETAIL,
                        arguments = listOf(navArgument("personajeId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val personajeId = backStackEntry.arguments?.getInt("personajeId")
                        PersonajeDetailScreen(personajeId = personajeId)
                    }
                }
            }
        }
    }
}
package com.example.p1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.p1.ui.screens.*
import com.example.p1.ui.theme.P1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1Theme {
                AppNavigation()
            }
        }
    }
}
@Preview
@Composable
fun AppNavigation() {
    // 1. El NavController es el que ejecuta las órdenes de movimiento
    val navController = rememberNavController()

    // 2. El NavHost es el mapa que define qué pantalla mostrar
    NavHost(
        navController = navController,
        startDestination = HomeRoute // Pantalla con la que inicia la app
    ) {
        // Definimos la ruta de Inicio
        composable<HomeRoute> {
            HomeScreen(
                onNavigateToProfile = { navController.navigate(ProfileRoute) },
                onNavigateToDetail = { id, nombre ->
                    navController.navigate(DetailRoute(itemId = id, title = nombre))
                }
            )
        }

        // Definimos la ruta de Perfil
        composable<ProfileRoute> {
            ProfileScreen(onBack = { navController.popBackStack() })
        }

        // Definimos la ruta de Detalle (Extrayendo parámetros)
        composable<DetailRoute> { backStackEntry ->
            // toRoute() convierte automáticamente los datos de la URL en nuestra clase DetailRoute
            val args: DetailRoute = backStackEntry.toRoute()

            DetailScreen(
                itemId = args.itemId,
                title = args.title,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

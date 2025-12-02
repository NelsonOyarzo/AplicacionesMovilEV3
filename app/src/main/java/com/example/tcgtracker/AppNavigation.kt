
package com.example.tcgtracker

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.tcgtracker.viewmodel.CardViewModel

// Define las rutas de la aplicación para una navegación segura
object AppRoutes {
    const val CARD_LIST = "card_list"
    const val ADD_CARD = "add_card"
    const val EDIT_CARD = "edit_card/{cardId}"

    fun editCardRoute(cardId: String) = "edit_card/$cardId"
}

@Composable
fun AppNavigation(navController: NavHostController, cardViewModel: CardViewModel) {
    NavHost(navController = navController, startDestination = AppRoutes.CARD_LIST) {
        composable(AppRoutes.CARD_LIST) {
            CardListScreen(
                viewModel = cardViewModel,
                onAddCard = { navController.navigate(AppRoutes.ADD_CARD) },
                onEditCard = { cardId ->
                    navController.navigate(AppRoutes.editCardRoute(cardId))
                }
            )
        }
        composable(AppRoutes.ADD_CARD) {
            AddCardScreen(
                viewModel = cardViewModel,
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = AppRoutes.EDIT_CARD,
            arguments = listOf(navArgument("cardId") { type = NavType.StringType })
        ) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getString("cardId")
            if (cardId != null) {
                EditCardScreen(
                    viewModel = cardViewModel,
                    cardId = cardId,
                    onNavigateUp = { navController.navigateUp() }
                )
            }
        }
        // TODO: Implementar las pantallas de Login, Home, Detalle y Ajustes
    }
}

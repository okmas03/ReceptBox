package cz.utb.receptbox.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cz.utb.receptbox.ui.screens.favorites.FavoritesScreen
import cz.utb.receptbox.ui.screens.recipes.RecipesScreen
import cz.utb.receptbox.ui.screens.shopping.ShoppingListScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destination.RECIPES.route,
        modifier = modifier
    ) {
        composable(Destination.RECIPES.route) { RecipesScreen() }
        composable(Destination.FAVORITES.route) { FavoritesScreen() }
        composable(Destination.SHOPPING.route) { ShoppingListScreen() }
        // neskôr: composable("recipe/{id}") { RecipeDetailScreen(...) }
    }
}
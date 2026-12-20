package cz.utb.receptbox.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/** Položky spodného menu. Poradie tu = poradie v lište. */
enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    RECIPES("recipes", "Recepty", Icons.Outlined.Restaurant),
    FAVORITES("favorites", "Oblíbené", Icons.Outlined.FavoriteBorder),
    SHOPPING("shopping", "Nákup", Icons.Outlined.ShoppingCart)
}
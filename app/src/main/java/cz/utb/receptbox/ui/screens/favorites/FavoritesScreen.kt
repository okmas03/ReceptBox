package cz.utb.receptbox.ui.screens.favorites

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

@Composable
fun FavoritesScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Oblíbené")
        PlaceholderContent("TODO: uložené recepty")
    }
}

@Preview(showBackground = true)
@Composable
private fun FavoritesScreenPreview() {
    ReceptBoxTheme { FavoritesScreen() }
}
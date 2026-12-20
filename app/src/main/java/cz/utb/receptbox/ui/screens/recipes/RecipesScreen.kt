package cz.utb.receptbox.ui.screens.recipes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

@Composable
fun RecipesScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Co dnes uvaříte?")
        PlaceholderContent("TODO: vyhledávání, filtry, recept dne")
    }
}

@Preview(showBackground = true)
@Composable
private fun RecipesScreenPreview() {
    ReceptBoxTheme { RecipesScreen() }
}
package cz.utb.receptbox.ui.screens.recipes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

@Composable
fun RecipesScreen(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }

    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Co dnes uvaříte?")
        RecipeSearchBar(
            query = query,
            onQueryChange = { query = it },
            onFiltersClick = { /* neskôr otvorí filtre */ },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        PlaceholderContent("TODO: kategorie, recept dne")
    }
}

@Preview(showBackground = true)
@Composable
private fun RecipesScreenPreview() {
    ReceptBoxTheme { RecipesScreen() }
}
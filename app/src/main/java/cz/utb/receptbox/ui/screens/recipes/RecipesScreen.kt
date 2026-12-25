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

// Zatiaľ napevno, neskôr prídu z TheMealDB
private val categories = listOf("Kuřecí", "Hovězí", "Těstoviny", "Dezerty")

@Composable
fun RecipesScreen(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }

    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Co dnes uvaříte?")
        RecipeSearchBar(
            query = query,
            onQueryChange = { query = it },
            onFiltersClick = { /* neskôr otvorí filtre */ },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        CategoryRow(
            categories = categories,
            selected = selectedCategory,
            onSelect = { selectedCategory = it },
            modifier = Modifier.padding(top = 6.dp)
        )
        PlaceholderContent("TODO: recept dne")
    }
}

@Preview(showBackground = true)
@Composable
private fun RecipesScreenPreview() {
    ReceptBoxTheme { RecipesScreen() }
}
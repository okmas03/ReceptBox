package cz.utb.receptbox.ui.screens.recipes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.utb.receptbox.model.Meal
import cz.utb.receptbox.model.sampleMeals
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.RecipeCard
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

// Zatiaľ napevno, neskôr prídu z TheMealDB
private val categories = listOf("Kuřecí", "Hovězí", "Těstoviny", "Dezerty")

@Composable
fun RecipesScreen(modifier: Modifier = Modifier) {
    // 1. Čo si obrazovka pamätá
    var query by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }
    var favoriteIds by rememberSaveable { mutableStateOf(listOf<String>()) }

    // 2. Ktoré recepty sa majú zobraziť
    val isFiltering = query.isNotBlank() || selectedCategory != null
    val foundMeals = sampleMeals.filter { meal ->
        meal.name.contains(query.trim(), ignoreCase = true) &&
                (selectedCategory == null || meal.category == selectedCategory)
    }

    // 3. Ako to vyzerá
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
            modifier = Modifier.padding(vertical = 12.dp)
        )

        if (foundMeals.isEmpty()) {
            PlaceholderContent("Nic jsme nenašli")
        } else {
            MealGrid(
                // Pri hľadaní sa "Recept dne" skryje
                mealOfTheDay = if (isFiltering) null else foundMeals.first(),
                meals = if (isFiltering) foundMeals else foundMeals.drop(1),
                favoriteIds = favoriteIds,
                onFavoriteClick = { meal ->
                    favoriteIds = if (meal.id in favoriteIds) {
                        favoriteIds - meal.id
                    } else {
                        favoriteIds + meal.id
                    }
                },
                onMealClick = { /* neskôr otvorí detail */ },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/** Recept dňa cez celú šírku a pod ním recepty v dvoch stĺpcoch. */
@Composable
private fun MealGrid(
    mealOfTheDay: Meal?,
    meals: List<Meal>,
    favoriteIds: List<String>,
    onFavoriteClick: (Meal) -> Unit,
    onMealClick: (Meal) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (mealOfTheDay != null) {
            // GridItemSpan(2) = položka zaberie oba stĺpce
            item(span = { GridItemSpan(2) }) { SectionTitle("Recept dne") }
            item(span = { GridItemSpan(2) }) {
                RecipeCard(
                    meal = mealOfTheDay,
                    isFavorite = mealOfTheDay.id in favoriteIds,
                    onFavoriteClick = { onFavoriteClick(mealOfTheDay) },
                    onClick = { onMealClick(mealOfTheDay) },
                    featured = true
                )
            }
        }

        item(span = { GridItemSpan(2) }) {
            SectionTitle(if (mealOfTheDay != null) "Další recepty" else "Nalezené recepty")
        }
        items(meals, key = { it.id }) { meal ->
            RecipeCard(
                meal = meal,
                isFavorite = meal.id in favoriteIds,
                onFavoriteClick = { onFavoriteClick(meal) },
                onClick = { onMealClick(meal) }
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Preview(showBackground = true)
@Composable
private fun RecipesScreenPreview() {
    ReceptBoxTheme { RecipesScreen() }
}
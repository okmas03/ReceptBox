package cz.utb.receptbox.ui.screens.recipes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.utb.receptbox.model.Meal
import cz.utb.receptbox.model.sampleMeals
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.RecipeCard
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

// Kategórie v rade čipov. Názvy sa musia zhodovať s MealRepository.
private val categories = listOf("Kuřecí", "Hovězí", "Těstoviny", "Dezerty")

/** Prepojí ViewModel s obrazovkou. */
@Composable
fun RecipesScreen(
    modifier: Modifier = Modifier,
    viewModel: RecipesViewModel = viewModel()
) {
    RecipesContent(
        state = viewModel.uiState,
        onQueryChange = viewModel::onQueryChange,
        onCategorySelect = viewModel::onCategorySelect,
        onFavoriteClick = viewModel::onFavoriteClick,
        onRetry = { viewModel.load() },
        modifier = modifier
    )
}

/** Vzhľad obrazovky, nevie nič o API. */
@Composable
private fun RecipesContent(
    state: RecipesUiState,
    onQueryChange: (String) -> Unit,
    onCategorySelect: (String?) -> Unit,
    onFavoriteClick: (Meal) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Co dnes uvaříte?")
        RecipeSearchBar(
            query = state.query,
            onQueryChange = onQueryChange,
            onFiltersClick = { /* neskôr otvorí filtre */ },
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        CategoryRow(
            categories = categories,
            selected = state.selectedCategory,
            onSelect = onCategorySelect,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        when {
            state.isLoading -> PlaceholderContent("Načítání receptů…")
            state.isError -> ErrorContent(onRetry, Modifier.weight(1f))
            state.meals.isEmpty() -> PlaceholderContent("Nic jsme nenašli")
            else -> MealGrid(
                // Pri hľadaní sa "Recept dne" skryje
                mealOfTheDay = if (state.isFiltering) null else state.mealOfTheDay,
                meals = state.meals,
                favoriteIds = state.favoriteIds,
                onFavoriteClick = onFavoriteClick,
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
    favoriteIds: Set<String>,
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

/** Chyba načítania s tlačidlom na nový pokus. */
@Composable
private fun ErrorContent(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = "Recepty teď nejde načíst. Zkontrolujte připojení k internetu.",
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(onClick = onRetry) { Text("Zkusit znovu") }
    }
}

@Preview(showBackground = true)
@Composable
private fun RecipesScreenPreview() {
    ReceptBoxTheme {
        RecipesContent(
            state = RecipesUiState(
                mealOfTheDay = sampleMeals.first(),
                meals = sampleMeals.drop(1),
                isLoading = false
            ),
            onQueryChange = {},
            onCategorySelect = {},
            onFavoriteClick = {},
            onRetry = {}
        )
    }
}
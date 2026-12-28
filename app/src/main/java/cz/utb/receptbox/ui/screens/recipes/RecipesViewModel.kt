package cz.utb.receptbox.ui.screens.recipes

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.receptbox.data.MealRepository
import cz.utb.receptbox.model.Meal
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Všetko, čo obrazovka potrebuje vedieť. */
data class RecipesUiState(
    val query: String = "",
    val selectedCategory: String? = null,
    val favoriteIds: Set<String> = emptySet(),
    val mealOfTheDay: Meal? = null,
    val meals: List<Meal> = emptyList(),
    val isLoading: Boolean = true,
    val isError: Boolean = false
) {
    val isFiltering: Boolean
        get() = query.isNotBlank() || selectedCategory != null
}

class RecipesViewModel : ViewModel() {
    private val repository = MealRepository()
    private var loadJob: Job? = null

    var uiState by mutableStateOf(RecipesUiState())
        private set

    init {
        load()
    }

    fun onQueryChange(query: String) {
        uiState = uiState.copy(query = query)
        load(delayMillis = 400) // počká, kým používateľ dopíše
    }

    fun onCategorySelect(category: String?) {
        uiState = uiState.copy(selectedCategory = category)
        load()
    }

    fun onFavoriteClick(meal: Meal) {
        val ids = uiState.favoriteIds
        uiState = uiState.copy(
            favoriteIds = if (meal.id in ids) ids - meal.id else ids + meal.id
        )
    }

    fun load(delayMillis: Long = 0) {
        loadJob?.cancel() // staré hľadanie už netreba
        loadJob = viewModelScope.launch {
            delay(delayMillis)
            uiState = uiState.copy(isLoading = true, isError = false)
            try {
                val mealOfTheDay = uiState.mealOfTheDay ?: repository.getRandomMeal()
                val meals = repository.findMeals(
                    query = uiState.query.trim(),
                    category = uiState.selectedCategory
                )
                uiState = uiState.copy(
                    mealOfTheDay = mealOfTheDay,
                    meals = meals,
                    isLoading = false
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                uiState = uiState.copy(isLoading = false, isError = true)
            }
        }
    }
}
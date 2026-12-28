package cz.utb.receptbox.data

import cz.utb.receptbox.model.Meal

class MealRepository(private val api: MealApi = MealApi.create()) {

    suspend fun getRandomMeal(): Meal? =
        api.random().toMeals().firstOrNull()

    /** Recepty na úvod, kým používateľ nič nehľadá. */
    suspend fun getStartMeals(): List<Meal> =
        api.searchByLetter("b").toMeals().shuffled().take(20)

    /** Hľadanie podľa názvu, kategórie alebo oboch naraz. */
    suspend fun findMeals(query: String, category: String?): List<Meal> =
        if (query.isNotBlank()) {
            api.searchByName(query).toMeals()
                .filter { category == null || it.category == category }
        } else if (category != null) {
            // filter.php kategóriu v odpovedi neposiela, preto ju doplníme
            val apiName = categoryNames.entries.first { it.value == category }.key
            api.filterByCategory(apiName).toMeals().map { it.copy(category = category) }
        } else {
            getStartMeals()
        }
}

/** Prevod z tvaru API na náš Meal. */
private fun MealsResponse.toMeals(): List<Meal> =
    meals.orEmpty().mapNotNull { dto ->
        Meal(
            id = dto.idMeal ?: return@mapNotNull null,
            name = dto.strMeal.orEmpty(),
            category = dto.strCategory.orEmpty().let { categoryNames[it] ?: it },
            cuisine = dto.strArea.orEmpty().let { cuisineNames[it] ?: it },
            imageUrl = dto.strMealThumb
        )
    }.distinctBy { it.id }

private val categoryNames = mapOf(
    "Beef" to "Hovězí",
    "Breakfast" to "Snídaně",
    "Chicken" to "Kuřecí",
    "Dessert" to "Dezerty",
    "Goat" to "Kozí",
    "Lamb" to "Jehněčí",
    "Miscellaneous" to "Ostatní",
    "Pasta" to "Těstoviny",
    "Pork" to "Vepřové",
    "Seafood" to "Mořské plody",
    "Side" to "Přílohy",
    "Starter" to "Předkrmy",
    "Vegan" to "Veganské",
    "Vegetarian" to "Vegetariánské"
)

// Čo tu nie je, zobrazí sa po anglicky. Pokojne dopĺňaj.
private val cuisineNames = mapOf(
    "American" to "Americká",
    "United States" to "Americká",
    "Australian" to "Australská",
    "British" to "Britská",
    "Canadian" to "Kanadská",
    "Chinese" to "Čínská",
    "Egyptian" to "Egyptská",
    "Filipino" to "Filipínská",
    "French" to "Francouzská",
    "Greek" to "Řecká",
    "Indian" to "Indická",
    "India" to "Indická",
    "Italian" to "Italská",
    "Japanese" to "Japonská",
    "Malaysian" to "Malajsijská",
    "Mexican" to "Mexická",
    "Moroccan" to "Marocká",
    "Polish" to "Polská",
    "Spanish" to "Španělská",
    "Syrian" to "Syrská",
    "Thai" to "Thajská",
    "Turkish" to "Turecká",
    "Uruguayan" to "Uruguayská",
    "Vietnamese" to "Vietnamská"
)
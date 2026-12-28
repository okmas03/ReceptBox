package cz.utb.receptbox.model

data class Meal(
    val id: String,
    val name: String,
    val category: String,
    val cuisine: String,
    val imageUrl: String? = null
)
/** Ukážkové recepty, kým nenapojíme TheMealDB. */
val sampleMeals = listOf(
    Meal("1", "Teriyaki Chicken Casserole", "Kuřecí", "Japonská"),
    Meal("2", "Spicy Arrabiata Penne", "Vegetariánské", "Italská"),
    Meal("3", "Shakshuka", "Vegetariánské", "Egyptská"),
    Meal("4", "Chicken Handi", "Kuřecí", "Indická"),
    Meal("5", "Apple Frangipan Tart", "Dezerty", "Britská"),
    Meal("6", "Beef Wellington", "Hovězí", "Britská"),
    Meal("7", "Lasagne", "Těstoviny", "Italská")
)
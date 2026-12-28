package cz.utb.receptbox.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

/** Odpoveď servera. Keď sa nič nenájde, meals je null. */
data class MealsResponse(val meals: List<MealDto>?)

/** Recept tak, ako ho posiela TheMealDB. Názvy sa musia zhodovať s JSON. */
data class MealDto(
    val idMeal: String?,
    val strMeal: String?,
    val strCategory: String?,
    val strArea: String?,
    val strMealThumb: String?
)

interface MealApi {
    @GET("random.php")
    suspend fun random(): MealsResponse

    @GET("search.php")
    suspend fun searchByName(@Query("s") name: String): MealsResponse

    @GET("search.php")
    suspend fun searchByLetter(@Query("f") letter: String): MealsResponse

    @GET("filter.php")
    suspend fun filterByCategory(@Query("c") category: String): MealsResponse

    companion object {
        fun create(): MealApi = Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/api/json/v1/1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MealApi::class.java)
    }
}
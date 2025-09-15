

object LocalDatabase {
    private val foods = listOf(
        Food("Completo", 6.25f, "CP71"),
        Food("Taco", 5.5f, "TC21"),
        Food("Paella", 12f, "PL09"),
        Food("Arepa", 3.75f, "AP35")
    )

    fun getAllSortedFoods() = foods.sortedBy { it.name }

    fun searchFoodByCode(code: String): Food? {
        return try {
            foods.last { it.code.lowercase() == code.lowercase() }
        } catch (e: Exception) {
            null
        }
    }
}
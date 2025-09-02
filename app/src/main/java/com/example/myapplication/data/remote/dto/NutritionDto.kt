import com.example.myapplication.data.model.NutritionInfo

data class NutritionDto(
    val calories: Int,
    val protein: String,
    val fat: String,
    val carbs: String,
    val fiber: String,
    val sugar: String,
    val sodium: String
) {
    fun toDomain(): NutritionInfo = NutritionInfo(
        calories = calories,
        protein = protein.replace("g", "").toDoubleOrNull() ?: 0.0,
        fat = fat.replace("g", "").toDoubleOrNull() ?: 0.0,
        carbs = carbs.replace("g", "").toDoubleOrNull() ?: 0.0,
        fiber = fiber.replace("g", "").toDoubleOrNull() ?: 0.0,
        sugar = sugar.replace("g", "").toDoubleOrNull() ?: 0.0,
        sodium = sodium.replace("mg", "").toDoubleOrNull() ?: 0.0
    )
}
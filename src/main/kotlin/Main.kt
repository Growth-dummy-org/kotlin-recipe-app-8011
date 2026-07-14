// Kotlin recipe application (build variant 5)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Recipe(val id: Int, val name: String, val tags: String? = null)

fun main() {
    val items = mutableListOf<Recipe>()
    items.add(Recipe(1, "first"))

    val first: Recipe? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}

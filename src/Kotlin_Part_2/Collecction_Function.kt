package Kotlin_Part_2

fun main() {

    // -------------------- LIST --------------------
    println("----- LIST -----")
    val list = listOf(1, 2, 3, 4, 5)
    println("List: $list")

    // Mutable List
    val mutableList = mutableListOf(10, 20, 30)
    mutableList.add(40)
    mutableList.remove(20)
    println("Mutable List: $mutableList")

    // List functions
    val evenNumbers = list.filter { it % 2 == 0 }
    println("Even Numbers: $evenNumbers")

    val doubled = list.map { it * 2 }
    println("Doubled List: $doubled")


    // -------------------- SET --------------------
    println("\n----- SET -----")
    val set = setOf(1, 2, 3, 3, 4)
    println("Set (no duplicates): $set")

    val mutableSet = mutableSetOf("A", "B")
    mutableSet.add("C")
    mutableSet.add("A") // ignored
    println("Mutable Set: $mutableSet")


    // -------------------- MAP --------------------
    println("\n----- MAP -----")
    val map = mapOf(
        "name" to "Deepak",
        "age" to 25
    )
    println("Map: $map")
    println("Name: ${map["name"]}")

    val mutableMap = mutableMapOf<String, Int>()
    mutableMap["A"] = 1
    mutableMap["B"] = 2
    println("Mutable Map: $mutableMap")


    // -------------------- FIND & LOOP --------------------
    println("\n----- EXTRA OPERATIONS -----")
    val nums = listOf(10, 20, 30, 40)

    val found = nums.find { it > 15 }
    println("First >15: $found")

    println("Loop through list:")
    for (num in nums) {
        println(num)
    }


    // -------------------- REAL EXAMPLE --------------------
    println("\n----- REAL EXAMPLE -----")
    data class Recipe(val name: String)

    val recipes = listOf(
        Recipe("Pizza"),
        Recipe("Burger"),
        Recipe("Pasta")
    )

    val filteredRecipes = recipes.filter { it.name.startsWith("P") }
    println("Recipes starting with P: $filteredRecipes")
}
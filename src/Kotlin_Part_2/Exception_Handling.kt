package Kotlin_Part_2

fun main() {

    try {
        val a = "abc".toInt()
    }
    catch (e: NumberFormatException) {
        println("String cannot be converted to number because of ${e.message}")
    }
    catch (e: Exception) {
        println("String cannot be converted")
    }
    finally {
        println("I will execute everything")
    }

    println("Processing Done")

    // Handle isEven exception properly
    try {
        isEven(3)
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }
}

fun isEven(num: Int) {
    if (num % 2 != 0) {
        throw IllegalArgumentException("Number is not Even")
    }
    println("Number is Even")
}
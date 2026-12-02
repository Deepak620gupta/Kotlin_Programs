package Kotlin_Part_2

fun main() {

    // Non-nullable
    var name: String = "Deepak"
    println(name.length)

    // Nullable
    var nullableName: String? = null

    // Safe call
    println(nullableName?.length)

    // Elvis operator
    val length = nullableName?.length ?: 0
    println(length)

    // Not null assertion (danger)
    var str: String? = "Hello"
    println(str!!.length)

    // Safe check
    if (nullableName != null) {
        println(nullableName.length)
    } else {
        println("Value is null")
    }
}
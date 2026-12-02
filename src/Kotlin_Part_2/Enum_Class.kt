package Kotlin_Part_2

// enum ko function ke bahar define karna zaroori hota hai
enum class Direction(val num: Int) {
    East(1),
    West(2),
    North(3),
    South(4);

    fun printDirectionName() {
        println("Name of direct. is $this")
    }
}

fun main() {
    val dir = Direction.East

    // println(dir.ordinal)
    //  for (i in Direction.values())
    // println(i.name)
// }

    dir.printDirectionName()
}
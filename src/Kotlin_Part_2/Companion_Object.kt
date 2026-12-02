package Kotlin_Part_2

fun main() {
    var person1 = User.create("student")
    println(person1.type)
}

class User private constructor(val type: String) {

    companion object Factory {

        fun create(type: String): User {
            return when (type) {
                "student" -> User("student")
                "teacher" -> User("teacher")
                else -> User("person")
            }
        }
    }
}
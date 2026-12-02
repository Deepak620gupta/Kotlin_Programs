package Kotlin_Part_2



//object Declaration
/*fun Kotlin_Part_2.main() {
    println(ABC.name)
    ABC.getName()
}
object ABC{
    val name = "ABC"
    fun getName() {
        println("Name is ABC")
    }
}*/

//Object Expression






interface Type {
    fun type()
}

// Singleton object
object ABC {
    val name = "ABC"
    fun getName() {
        println("Name is ABC")
    }
}

fun main() {

    val obj = object : Type {

        val name = "ABC"

        fun getName() {
            println("Name is ABC")
        }

        override fun type() {
            println("This is anonymous object")
        }
    }

    println(obj.name)
    obj.type()
}
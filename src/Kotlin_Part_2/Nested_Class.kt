package Kotlin_Part_2

class OuterClass{
    private var name= "OuterClass"

    inner class InnerClass{
        fun innerFunction() {
            println("Inside Inner class $name")
        }
    }
}

fun main() {
    var inClass = OuterClass().InnerClass()
    inClass.innerFunction()
}
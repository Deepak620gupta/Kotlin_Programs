package Kotlin_Part_2

abstract class Animal {

    abstract fun makeSound()

    fun sleep() {
        println("Animal is sleeping")
    }
}

class Dog : Animal() {

    override fun makeSound() {
        println("Dog barks")
    }
}

class Cat : Animal() {

    override fun makeSound() {
        println("Cat meows")
    }
}

fun main() {
    val dog = Dog()
    dog.makeSound()
    dog.sleep()

    val cat = Cat()
    cat.makeSound()
    cat.sleep()
}
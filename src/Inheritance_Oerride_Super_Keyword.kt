import java.awt.Color

/*fun Kotlin_Part_2.main(){
    var Car = Car()
    println(Car.name)
    Car.drive()

}
open class Vehicle{
    open var name="Vehicle"
    open  fun drive() {
        println("Vehicle is driving")
    }
}

class Car:Vehicle(){

    override var name= "Car"
    override fun drive() {
      println("Car is Driving")
    }
}*/

// super keyword

/*fun Kotlin_Part_2.main(){
    var Car = Car(carColor = "Yello")
    println(Car.name)
    Car.drive()

}
open class Vehicle(var color: String){
    init {
        println("vehicle class created")
    }
    open var name="Vehicle"
    open  fun drive() {
        println("Vehicle is driving")
    }
}

class Car(var carColor: String):Vehicle(carColor) {

    init {
        println("car class created")
    }
    override var name = "Car"
    override fun drive() {
        super.drive()
        println("Car is Driving")
    }
}*/

fun main(){
    var animal=Dog()
    println(animal.sound())

}

open class Animal {
    open fun sound() {
        println("Animal sound")
    }
}

class Dog : Animal() {
    override fun sound() {
        super.sound()   // call parent method
        println("Dog barks")
    }
}
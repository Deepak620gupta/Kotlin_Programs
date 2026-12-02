package Kotlin_Part_2

// internal class (visible within same module)
internal open class Person {

    // public (default)
    var name: String = "John"

    // private (only inside this class)
    private var age: Int = 25

    // protected (accessible in subclasses)
    protected var salary: Double = 50000.0

    // public method
    fun showName() {
        println("Name: $name")
    }

    // private method
    private fun showAge() {
        println("Age: $age")
    }

    // protected method
    protected fun showSalary() {
        println("Salary: $salary")
    }

    // internal method
    internal fun showDetails() {
        showName()   //
        showAge()    // (same class)
        showSalary() // (same class)
    }
}

// subclass
private class Employee : Person() {

    fun accessProtected() {
        // println(age)  private not accessible
        println(name)     //  public
        println(salary)   // protected (in subclass)

        showName()        //  public
        showSalary()      //  protected
        // showAge()  private not accessible
    }
}

fun main() {
    val emp = Employee()

    emp.showName()      //  public
    emp.showDetails()   // internal (same module)


}
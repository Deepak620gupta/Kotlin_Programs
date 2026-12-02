package Kotlin_Part_2


fun main() {

    var stud1 = Data_Class("Deepak", 8, 14)
    var stud2 = Data_Class("Rohit", 9, 15)
    var stud3 = stud2.copy(name = "Ayush")
    //  var(studName, studGrade, studAge) = stud2

    println(stud1.hashCode())
    println(stud2.hashCode())
    println(stud3.toString())

}

data class Data_Class(val name: String, var grade: Int, var age: Int)

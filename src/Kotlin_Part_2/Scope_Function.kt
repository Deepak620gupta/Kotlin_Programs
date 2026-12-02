//package Kotlin_Part_2

/*
Scope Function
-let
-run
-with
-apply
-also
 */
fun main(){
    var emp = Employee()
    emp.apply {
        id = 1
        name = "ABC"
    }

   var emp1 : Employee? = Employee()
    var  v = emp1?.let {
        //println(it.id)
    }

    var x =with(emp){
        //println(name)
        name
    }

    emp.run {
        println(name)
    }
}



class Employee{
    var id: Int =0
    var name: String= ""


}
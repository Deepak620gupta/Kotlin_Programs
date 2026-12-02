/*fun Kotlin_Part_2.main(){

    var person1=Person()
    println("Name of person is: ${person1.name}")
    person1.work()

}

class Person{
    var name= "Rohit"
    var age= 23
    var gender= "Male"
    var occupation= "Job"

    fun work(){
        print("$name is $occupation")
    }
    fun getAge(){
        print("Age is $age")
    }
    fun getGender(){
        print("Gender is $gender")
    }
}*/


fun main(){

    var person1=Person("Rohit",23,"Male","Job")
    var person2=Person("Puja",21,"Female","Actors")

    println("Name of person1 is: ${person1.name}")
    person1.work()
    person1.getAge()
    person1.getGender()

    println("Name of person1 is: ${person2.name}")
    person2.work()
    person2.getAge()
    person2.getGender()

}

class Person(var name: String, var age: Int,var gender: String, var occupation: String){

    fun work(){
        println("$name is $occupation")
    }
    fun getAge(){
        println("Age is $age")
    }
    fun getGender(){
        println("Gender is $gender")
    }
}
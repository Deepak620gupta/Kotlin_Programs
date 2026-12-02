fun main() {
   var derived =DerivedClass()
   println(derived.name1)
    //derived.method2()
    derived.method1()
}

 open class BaseClass{
     var  name1= "Base Class"
     fun  method1(){
         println("I am BaseClass")
     }
 }

class DerivedClass:BaseClass(){
    var  name2= "Derived Class"
    fun  method2(){
        println("I am $name2")
        println("I am DerivedClass")
    }
}
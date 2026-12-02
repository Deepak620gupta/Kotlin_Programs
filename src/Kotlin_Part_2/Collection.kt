package Kotlin_Part_2
// list for mutable
/*fun Kotlin_Part_2.main() {
    var list= mutableListOf(1,3,5,7)

    println(list)
    println(list.contains(5))
    println(list[0])
    list.set(2,10)
    println(list)
    var list1= listOf(0,2,9,1,3)
    list.addAll(list1)
    println(list)
}*/


// set for mutable

/*fun Kotlin_Part_2.main() {
    val subjectSet = mutableSetOf("CS","Math","Physics","Chemistry","CS","Physics")
    println(subjectSet)

    println(subjectSet.elementAt(3))
    println(subjectSet.contains("English"))
    subjectSet.add("English")
    println(subjectSet)
    subjectSet.remove("Math")
    println(subjectSet)
}*/

// map for mutable

fun main() {
    var map = mapOf(1 to "Rohit", 2 to "RajKumar", 3 to "Abhisekh")
    println(map)
    var mutableMap = mutableMapOf<Int, String>()
    mutableMap.put(1,"Adi")
    mutableMap.put(2,"Aditya")
    mutableMap.put(3,"Arav")
    mutableMap.put(4,"Aman")
println(mutableMap)
    mutableMap.replace(3,"jay")
    println(mutableMap)
    mutableMap.remove(4)
    println(mutableMap)
for ((key ,value) in mutableMap){
    println("$key:$value")
}

}
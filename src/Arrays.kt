/*fun Kotlin_Part_2.main() {
    val array1= arrayOf(10,29,87,66,54,43)

    println(array1.joinToString())
}*/

//find element and index

/*fun Kotlin_Part_2.main() {
    val array1 = arrayOf(10, 29, 87, 66, 54, 43)
    val array2= arrayOf("Ram","Shyam","Madan","sohan")

    for ((i,e) in array2.withIndex()){
        println("$i $e")
    }
}*/

// insert value in index array

/*fun Kotlin_Part_2.main() {
    val array1 = arrayOf(10, 29, 87, 66, 54, 43)
    val array2 = arrayOf("Ram", "Shyam", "Madan", "sohan")

    println("array1[2]:${array1[2]}")
    println(array1.get(3))
}*/


// insert value
fun main() {
    //val array1 = arrayOf(10, 29, 87, 66, 54, 43)
    var array2 = arrayOf("Ram", "Shyam", "Madan", "sohan")

  array2[2] = "Madan"
    array2.set(3,"Rahul")


    println("array1[2]: ${array2[2]}")
    println(array2.get(3))
}



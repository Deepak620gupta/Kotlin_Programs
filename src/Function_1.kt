/*fun Kotlin_Part_2.main(){
    var a=10
    var b= 20
    var add = addition(a,b)
    println("Addition of:$add")

}

fun addition(a1: Int,a2: Int): Int{
    return a1+a2
}*/


// Named arrgument
/*fun Kotlin_Part_2.main(){
    //var a=10
    //var b= 20
    var add = addition(60,20)
    println("Addition of:$add")

}

fun addition(a1: Int,a2: Int): Int{
    return a1+a2
}*/

// unit type
/*fun Kotlin_Part_2.main(){
    var a = 10
    var b = 20

    addition(a1 = 60, a2 = 70)
}

fun addition(a1: Int, a2: Int){
    println(a1 + a2)
}*/

// use same parameter

/*fun Kotlin_Part_2.main(){
    var a= 10
    var b= 20

    var add = addition(10,20,30)
    println("Addition of:$add")
}
fun addition(a1: Int,a2: Int,): Int{
    return a1+a2
}

fun addition(a1: Int,a2: Int,a3: Int): Int{
    return a1+a2+a3
}*/



fun main(){
    var a= 10
    var b= 20

    var add = ::addition
    println(add(70,80))

}

fun addition(a1: Int,a2: Int): Int{
    return a1+a2
}
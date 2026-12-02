package Kotlin_Part_2

fun main() {
    var circle= Circle()
    println(circle.area(4))
    println(circle.perimeter(4))
    var str = "Madam"
    println(str.isPalindrome())
}

class Circle {

    fun area(r: Int): Double {
        return 3.14 * r * r
    }

    fun perimeter(r: Int): Double {
        return 2 * r * 3.14
    }

}
fun String.isPalindrome(): Boolean{
    return this.lowercase()==this.lowercase().reversed()
}
// else-if
/*fun Kotlin_Part_2.main(){
     var a=35
    var b=40

   /* if (a>b){
        println("$a is greater than $b")
    }else{
        println("$b is greater than $a")

    }*/

    val c= if (a>b) a else b
    println("Greater than numaber is:$c")
}*/

// if-else if-else

fun main() {
    var marks = 67
    var grade = if (marks > 60) "Excellent" else if (marks < 60 && marks > 45) "Good" else "poor"

    println(grade)
}
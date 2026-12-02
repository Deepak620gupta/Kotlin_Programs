/*fun Kotlin_Part_2.main(){
    var a= 50
    var b= 10
    var opr= "sub"

    when(opr){
        //"add"-> println("Addition is: ${a+b}")
        "add"->{
            var c=a+b
            println("Addition is: $c")
        }
        "sub"-> println("Subtraction is: ${a-b}")
        "mul"-> println("Multiplication is: ${a*b}")
        "Div"-> println("Division is: ${a/b}")
        "mod"-> println("Remender is: ${a%b}")
else -> println("Invalid opertion")
    }
}*/


// 2nd apporach

/*fun Kotlin_Part_2.main(){
    var a= 50
    var b= 10
    var opr= "sub"

       var c= when(opr) {
           "add" -> a + b
           "sub" -> a - b
           "mul" -> a * b
           "Div" -> a / b
           "mod" -> a % b
           else -> 0
       }
    println("Result is:$c")
}*/

fun main() {
    var a = 13

    when (a) {
        11 -> println("value is 11")
        12 -> println("value is 12")

        in 13 until 16 -> {
            print("Number is between 13 and 16")
        }

        else -> println("not in range")

    }
}
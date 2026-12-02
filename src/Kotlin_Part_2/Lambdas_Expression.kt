package Kotlin_Part_2

/*fun Kotlin_Part_2.main() {

    var lambdaFunction1 = { a: Int, b: Int -> a + b }
    println(lambdaFunction1(2, 3))

    var lambdaFunction2 = { msg: String ->
        println("Hello Developer Deepak")
        println("Message is $msg")
    }

    lambdaFunction2("Hello")

    var lambdaMinus: (Int, Int) -> Int = { x, y -> x - y }

    var unitLambda = { msg: String -> print(msg) }

    var squareLambda: (Int) -> Int = { it * it }
    print("Square is: ${squareLambda(9)}")
}*/


    fun main() {
        arithmeticOpr(10, 20) { x, y -> x + y }
        arithmeticOpr(10, 20) { x, y -> x - y }
        arithmeticOpr(10, 20) { x, y -> x * y }
        arithmeticOpr(10, 20) { x, y -> x / y }
    }

    fun arithmeticOpr(a: Int, b: Int, fn: (Int, Int) -> Int) {
        val result = fn(a, b)
        println("Result is $result")
    }










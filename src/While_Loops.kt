/*fun Kotlin_Part_2.main(){
    var i= 1
    while (i<=5){
        println("This is my book")
        i++
    }
}*/

/*fun Kotlin_Part_2.main() {
    var choice: Int

    do {
        println("\n--- Calculator Menu ---")
        println("1. Add")
        println("2. Subtract")
        println("3. Multiply")
        println("4. Exit")
        print("Enter your choice: ")

        choice = readLine()!!.toInt()

        if (choice in 1..3) {
            print("Enter first number: ")
            val a = readLine()!!.toDouble()

            print("Enter second number: ")
            val b = readLine()!!.toDouble()

            when (choice) {
                1 -> println("Result: ${a + b}")
                2 -> println("Result: ${a - b}")
                3 -> println("Result: ${a * b}")
            }
        }

    } while (choice != 4)

    println("Program exited.")
}*/


// do-while loops


fun main(){

    var i=10
    do {
        println("This is my book")
        i++
    }while (i<=5)
}
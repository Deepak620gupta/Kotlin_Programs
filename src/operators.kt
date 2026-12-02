fun main() {
    val a = 10
    val b = 25
    println("Addition(a+b)= ${a + b}")
    println("Substration(a-b)= ${a - b}")
    println("Multiplication(a*b)= ${a * b}")
    println("Division(a/b)= ${a / b}")
    println("Modulus(a%b)= ${a % b}")

// assignment oper
    var x = 10
    x += 10
    println("x+=10 $x")
    x -= 10
    println("x-10 $x")
    x *= 10
    println("x*=10 $x")
    x /= 10
    println("x/=10 $x")
    x %= 10
    println("x%=10 $x")

    // Assingment
    val i = 10
    val j = 20
    println("i>j :${i > j}")
    println("i<j :${i < j}")
    println("i>=j :${i >= j}")
    println("i<=j :${i <= j}")
    println("i==j :${i == j}")
    println("i!=j :${i != j}")

    //logical

    val l = 10
    val m = 20
    val n = 30

    println("l>m && n>m :${l > m && n > m}")
    println("l>m || n>m :${l > m || n > m}")
    println("!(l>m) :${!(l > m)}")

    // Increment and Decrement oper

    var v = 10

    println("++v: ${++v}")
    println("v++: ${v++}")
    println("v :$v")
    println("--v: ${--v}")

    println("v--: ${v--}")
    println("v :$v")


}
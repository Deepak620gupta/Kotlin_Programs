package Kotlin_Part_2

interface Payment {
    fun pay(amount: Double)
}

class UPI : Payment {
    override fun pay(amount: Double) {
        println("Paid ₹$amount using UPI")
    }
}

class CreditCard : Payment {
    override fun pay(amount: Double) {
        println("Paid ₹$amount using Credit Card")
    }
}

fun main() {
    val payment: Payment = UPI()
    payment.pay(500.0)
}
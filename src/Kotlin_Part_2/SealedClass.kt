package Kotlin_Part_2

fun main() {
    var loading = Result.Loading()
    var success = Success()
    var failure = Failure()

    stateCheck(loading)
    stateCheck(success)
    stateCheck(failure)
}

fun stateCheck(state: Result) {

    when (state) {
        is Failure -> println("State is Failure")
        is Result.Loading -> println("State is Loading")
        is Success -> println("State is Success")
    }
}

sealed class Result {
    class Loading : Result()
}

class Success : Result()
class Failure : Result()
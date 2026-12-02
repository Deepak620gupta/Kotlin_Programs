
// Setter


/*fun Kotlin_Part_2.main(){
 var Voter=Voter()
 Voter.ageToVote=13
 println(Voter.ageToVote)
}

class Voter{
    var ageToVote=18
        get() = field
        set(value) {
            if (value<18){
                println("Age to vote cannot be lesser than the 18")
            }
            else{
                field=value
            }
        }
}*/

// Getter

fun main(){
    var Voter=Voter()
    Voter.ageToVote=13
    println(Voter.ageToVote)
    println(Voter.nameOfVoter)
}

class Voter{
    var ageToVote=18
        get() = field
        set(value) {
            if (value<18){
                println("Age to vote cannot be lesser than the 18")
            }
            else{
                field=value
            }
        }
    var nameOfVoter: String= "Rohit"
        get() {
            return "$field is eligible to vote"
        }
}
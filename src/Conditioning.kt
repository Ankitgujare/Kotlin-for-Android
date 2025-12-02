import oops.Animal
import kotlin.math.E

fun P1(x:Int=12){



    when(x){
        1-> println("Its One")
        2-> println("Its Two")
        3-> println("Its Three")
        4-> println("Its Four")
        5-> println("Its Five")
       else-> println("Not in the Range")
    }


}


enum class Bit{
    ZERO,ONE
}

fun p2(X:Int){

   var Text= when(X){
        1-> println("One")
        2-> println("Two")
        else-> println("Not in Range")
   }
}

fun p4( N:Int){
    var validNumbers=2..20
    when (N) {
        in 1..10 -> print("x is in the range")
        in validNumbers -> print("x is valid")
        !in 10..20 -> print("x is outside the range")
        else -> print("none of the above")
    }

}


fun hasPrefix(x:Any)=when(x){
    is String-> x.startsWith("Prefix")
    else->false
}

sealed class Animal1{
    data class Cat(val Mousehunter:Boolean):Animal1()
    data class Dog(val Breed: String):Animal1()


}

  fun feedDog(){
    println("Feeding to Dog")
}

fun feedCat(){
    println("Feeding to Cat")
}

fun FeedAnimal(animal: Animal1){
    when(animal){
        is Animal1.Dog->feedDog();
        is Animal1.Cat->{
            if (animal.Mousehunter){
                feedCat()
            }else{
                println("Unknown Animal")
            }

        }

    }
}
fun main() {

    var dog=Animal1.Dog("Labrador")
    var LazyCat=Animal1.Cat(true)
    var HunterCat=Animal1.Cat(false)


    FeedAnimal(dog)
    FeedAnimal(LazyCat)
    FeedAnimal(HunterCat)
}
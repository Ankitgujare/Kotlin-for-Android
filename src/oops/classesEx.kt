package oops




//class persion (var Name: String, var Roll:Int,var Branch: String="BE"){
//
//    var N:String=Name;
//
//    init {
//        println("the Object is Intilized Im Init One")
//    }
//
//
//    fun Show(){
//        println("The name is $N")
//    }
//
//
//    init {
//        println("the Object is Intilized Im Init two")
//    }
//
//
//
//}

class person(var pets:MutableList<Pet> = mutableListOf())

class Pet(

    var Name:String,
    var Age:Int,
    var Gender:String,
    var breed:String


) {


    constructor(owner:person,name:String,Age:Int,Gender:String,breed:String):this(name,Age,Gender,breed){
        owner.pets.add(this)
    }


}









class student(
    var roll:Int,
    var Name:String,
    var Branch:String
){
    var Gender:String="Male"


    fun GetInfo(){
        println("Name $Name RollNumber $roll Branch is $Branch And Gender $Gender")
    }
}
fun main(){
//    var s1=student(101,"shreya","BE")
//    s1.Gender="Female"
//    s1.GetInfo()


   var Leena =person()

    val bruno = Pet(Leena, "Bruno", 3, "Male", "Labrador")
    val Luna = Pet(Leena, "Luna", 2, "Female", "Beagle")



    for (pet in Leena.pets){
        println(pet.Name)
        println(pet.Age)
        println(pet.Gender)
        println(pet.breed)
    }







}
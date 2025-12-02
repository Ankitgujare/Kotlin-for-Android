package UseCase.Nullability






fun getName(name:String?){
    println(name?.length)
}

fun main(){
    getName("Aman")
    getName(name = null)

}
//it will Just Work Like
//if(name !=null){
//    println(name.length)
//}

// Safe call !=null is Dosent Means Skip the Printing



package UseCase.Nullability

fun main(){
    getLen("Harsh")
    getLen(null)
}
fun getLen(name:String?){
    println(name?.length?:-1)
}
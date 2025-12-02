package UseCase

 data class person(
        val name:String,
        val age:Int
        )
fun main(){

    val p=person("Rahul",12)
    val p1=p.copy()
    println(p.name)
    println(p.age)
    println(p.component2())


    println(p1.equals(p))
}
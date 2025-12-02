import kotlin.reflect.typeOf

fun main() {

    var a:Byte=10
    var b:Int=a.toInt()
    println(b::class.simpleName)
    //Reflection
    println(a::class)

    var C:Short=123
    var D:Byte=C.toByte()
    println(D::class.simpleName)

    var apl:Char='a'
    var Number:Int= apl.code
    println(Number::class.simpleName +"The value is"+Number)

    var isRaining:Boolean=false
    println(isRaining.compareTo(false))




}
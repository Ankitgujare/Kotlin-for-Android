package oops

import add
import kotlin.reflect.KClass


class x{

}

fun x.add(a:Int,b:Int){
    println(a+b)
}

















val stringKClass: KClass<String> = String::class


class Person1(val name:String)


inline fun <reified T : Any> printClass() {
    val kClass: KClass<T> = T::class // ✅ Works!
    println(kClass.simpleName)
}

class Example {
    fun printFunctionType() { println("Class method") }
}

fun Example.printFunctionType(i: Int) { println("Extension function #$i") }
fun main() {
    var x=x()
    x.add(10,100)
}
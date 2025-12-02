package Conditioning.`when`

import add
import function.calColor


fun calEven(n:Int):String{
   return when{
        (n%2==0)-> "Even"
        else-> "Odd"
    }

}


fun add(a:Int,b:Int)=a+b

fun isEligible(age:Int):String{
    return when(age){
        18->"Eligible"
        else->"Not eligible"
    }
}


fun findLargest(n1:Int,n2:Int):Int{
    return when{
        n1>n2->n1
        else->n2
    }
}


fun main() {
    println(calEven(17))
    println(isEligible(2))
    println("The Largest Number is ${findLargest(100,20)}")
    println(add(10,20))
}
package oops
open class Rect {
    open fun draw() { println("Drawing a rectangle") }
    val borderColor: String get() = "black"
}

class FilledRec : Rect() {
    override fun draw() {
        super.draw()
        println("Filling the rectangle")
    }

    val fillColor: String get() = super.borderColor
}

open class Driver(var Key:Boolean=false){

    fun Drive(){
       if (Key!=false){
           println("Driver can Drive a Car")
       }else{
           println("Driver needs a key")
       }

    }
}

class owner(Key:Boolean):Driver(Key){


}




fun interface inpredifcate{
    fun Accept(i:Int):Boolean
}


var Even=inpredifcate{it % 2 == 0}

fun main() {
    var isEven=object :inpredifcate{
        override fun Accept(i: Int): Boolean {
           return i%2==0
        }

    }


    println(Even.Accept(121))

}
package oops

import kotlin.reflect.KClass


interface car{


     var highSpeed:String

    fun Drive()
    fun show(){
        println("Show in a car")
    }
}

class driver:car{
    override var highSpeed: String = ""
        get() = "the hight speed is $highSpeed"
        set(value) {
            field=value
        }

    override fun Drive() {
        println("Driver is Driving car")
    }

}



fun interface bike{

    fun Drive(n1:Int,n2:Int);



}



fun interface isOdd{

    fun check(x:Int):Boolean


}


 class Dog123{

    var Name="Bruno"
    var Age=3
    var Gender="Male"
    var Color="Black"


    fun DogInfo(){
        println("Name is $Name")
        println("Age $Age")
        println("Gender $Gender")
        println("Color $Color")
    }

}

class User(name:String)


class BlueprintHolder(var c:KClass<*>){
    fun PrintInfo(){
        println("The name of the class ${c.simpleName}")
    }
}




interface MyInterface{

    val prop:Int


    val PropertyWithImplementation:String
        get()="Hellow world"

    fun Display(){
        println(prop)
    }

}







interface A1{

    fun show(){
        println("In A show")
    }
}

interface B1{

     fun show(){
        println("In B1 show")
    }
}


interface B2{

    fun show(){
        println("In B2 show")
    }
}


class Myclass:B2,A1,B1 {

    override fun show() {
        super<A1>.show();
        super<B1>.show()
        super<B2>.show()
    }
}








class A2(val p: Int)
fun  main(){



}
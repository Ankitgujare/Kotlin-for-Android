package oops

import java.awt.Rectangle
import kotlin.time.times


open class Vehicle{
   open var Brand:String=""
   open var Model:String=""
    open fun GetInfo(){/*..*/}
}


class Car(override var Brand:String,override var Model:String):Vehicle(){
    override fun GetInfo(){
        println("The Model is $Model")
        println("The Brand is $Brand \n")
    }
}



open class Shape{
    open var Height:Int=0
    open var Width:Int=0

    open fun CalArea():Int{
        return 0
    }

}


class Rectangle(override var Height:Int, override var Width: Int):Shape(){
    override fun CalArea():Int {
      var Area:Int=Height * Width
        return Area
    }
}

open class Employee(){

   open var name:String="Default Name"
   open var Salary:Int=0

    open fun SetData( Name:String, Salary:Int){/*..*/}

}
class Manager():Employee(){
    override var name:String="Default Name"
    override var Salary:Int=0

    open var Dept:String="Default Dept"

    override fun SetData(Name: String, Salary: Int) {
        this.name=Name
        this.Salary=Salary
    }

    fun SetDept(Dept:String){
        this.Dept=Dept
    }


    fun GetInfo(){
        println("Name is $name ")
        println("Name is $Salary$ ")
        println("Name is $Dept ")
    }
}

open class Animal(){

    var Name:String?=null
    var Sound:String?=null






}


class dog():Animal(){

    var Breed:String?=null


    fun Display() {
        println(super.Name)
        println(super.Sound)
        println(this.Breed)

    }


    fun SetData(Name: String,Sound:String,Breed: String) {
        super.Name=Name
        super.Sound=Sound
        this.Breed=Breed
    }

}



open class Person{
    var Name:String?=null
    var Age:Int?=null

}


open class Student():Person(){
    var Grade:String?=null


}

class ClgStudent():Student(){
     var Major:String?=null


    fun Details(){
        println("Name is "+super.Name)
        println("Age "+super.Age)
        println("Grade"+super.Grade)
        println("Major"+this.Major +"\n")
    }
}




















 open class A{
    init {
        println("Inti Of A")
    }
 }

class B():A(){
  init {
      println("Inti of B")
  }
}




fun main(){


    var Namo=Car("TATA","TATA NANO 2008")
    var Honda_City=Car("Honda","VX")
    var Ferrari=Car("Ferrari","Sf90")

    Namo.GetInfo()
    Honda_City.GetInfo()
    Ferrari.GetInfo()


    var rec=oops.Rectangle(12,25)
    var Ans=rec.CalArea()
    println(Ans)






open class Base(val name:String){
    init{
        println("Initilizing the base class")
    }
    open val size: Int =
        name.length.also { println("Initilizing the size in the base class $it") }

}



    class Derived(
        name: String,
        val lastName: String,
    ): Base(name.replaceFirstChar { it.uppercase() }.also { println("Argument for the base class: $it") }) {

        init { println("Initializing a derived class") }

        override val size: Int =
            (super.size + lastName.length).also { println("Initializing size in the derived class: $it") }
    }  









    var s1=ClgStudent()
    s1.Name="Mohan"
    s1.Age=21
    s1.Grade="A"
    s1.Major="Computer Science"
    s1.Details()


    var Obj=B()



}
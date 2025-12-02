package UseCase.Generics

fun main(){

//   var tires=Tires(12)
//
//
//
//    var c1=Car(tires)
//    println(c1.gettires())
//    var c2=Car("18 in String")
//    println(c2.gettires())
//    var c3=Car(23)
//    println(c3.gettires())


    var box=Box("box 1")
    box.getValue()


    var p1=Pair("rohan",12)
    p1.getValue()

    var p2=Pair('A',97)
    p2.getValue()


    val c=Container(123)

    c.getValue()

}


data class Tires(
         val nTires:Int
        )


class Car<T>(var tires:T){
    fun gettires()= tires
}



//--------------------------------------------------------------------------------------------------------------------------------
//Practice Question On Generics


//Q1.
//
//Create a generic class Box<T> that stores a value of type T.
//Add a function getValue() that returns the value.





class Box<T>(private val value:T) {
    fun getValue():T=value
}


class Pair<A,B>(
    private val key:A,
    private val value:B
){
    fun getValue(){
        println("key is $key and value is $value")
    }
}



class Container<T>(private val values:T?){
    fun getValue() {
        if (values!=null) println("$values") else "Its Null"
    }
}



class Wraper<T>(){

}


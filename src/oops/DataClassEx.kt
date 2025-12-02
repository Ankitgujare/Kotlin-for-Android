package oops


class x1(var a:Int,var b:Int){
     operator fun component1()=a
     operator fun component2()=b

}



//data class per(var name:String,var Age:Int){
//   operator fun component2=name
//    operator fun
//
//}





fun main() {

  var a=x1(1,12)
    var(x1,y1)=a
    println(x1)
    println(y1)

}
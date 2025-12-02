package function

import Conditioning.Calcu


fun add(a:Int,b:Int):Int{
    return a+b;
}

fun calColor(color:String):String{

    return when(color){
        "Red"->"Color is red"
        "Black"->"COlor is black"
        else->"Unknown Color"

    }

}




fun main() {
    print(add(10,20))
    println(calColor("Black"))
}
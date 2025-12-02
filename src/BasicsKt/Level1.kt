package BasicsKt

import com.sun.source.tree.IfTree
import java.util.Objects
fun demo(x:Any){
    if (x is String){
        println("Type is String $x")
    }else if (x is Int){
        println("type is Int $x")
    }else{
        println("Unknown Type")
    }
}

fun main() {

   demo(true)


}
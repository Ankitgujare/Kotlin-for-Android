package UseCase

import oops.x


enum class Signal(val color:String) {
    STOP("RED"),READY("YELLOW"),GO("GREEN");


    val number:Int
        get()=when(this){
            STOP->1
            READY->2
            GO->3
        }
}


fun main() {


//    var signal=Signal.STOP
//    println(signal.color)
//    signal=Signal.READY
//    println(signal.color)
//
//    signal=Signal.GO
//    println(signal.number)



    for (s in Signal.entries){
        println(s)
    }




}


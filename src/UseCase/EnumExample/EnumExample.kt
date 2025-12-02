package UseCase.EnumExample

import java.sql.SQLOutput
import kotlin.math.sin

//Normal enum class
//enum class signals{
//    RED,GREEN,YELLOW
//}

//we can aslo have constructors in enum
enum class signals(val message:String){
    RED("STOP"),GREEN("GO"),YELLOW("GET READY")
}

fun executeSignals(){

    println(signals.YELLOW.message)
    println(signals.RED)

    val currentSignal=signals.YELLOW
    print("The Current Signal is so $currentSignal-> " )
    when(currentSignal){
        signals.RED -> print(signals.RED.message)
        signals.YELLOW-> print(signals.YELLOW.message)
        else-> print(signals.GREEN.message)

    }
}

enum class DIRRECTION{


    NORTH,SOUTH,EAST,WEST;

    var Country:String="INDIA"
}



interface checkValidOrnot{
    fun checkAge():String
}

enum class Age:checkValidOrnot{

    MINOR{
        override fun checkAge():String{
            return "Not Eligible"
        }
    },MAJOR{
        override fun checkAge(): String {
         return "Eligible"
        }
    }


}






fun enumWithProperties(){

    var dirrection:DIRRECTION=DIRRECTION.EAST
    println(dirrection.Country)




}








fun main() {
//   executeSignals()
//    println()
//   enumWithProperties()
    var c1:String=Age.MAJOR.checkAge()
    var c2:String=Age.MINOR.checkAge()

    println(c1)
    println(c2)
}
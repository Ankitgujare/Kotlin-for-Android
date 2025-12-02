package Conditioning

import java.awt.print.Printable
import java.time.DayOfWeek


fun Demo1(Value:String="0"){



    when(Value){

        "1"-> println("Its One")
        "2"-> println("its two")
        "3"-> println("its three")
        else-> println("its Default")

    }








}



fun DayOfWeek(Day:Int=1){

    when(Day){
        1-> println("Monday")
        2-> println("tuesday")
        3-> println("wed")
        4-> println("Thus")
        5-> println("Friday")
        6-> println("Saturday")
        7-> println("Sunday")
        else-> println("Invalid Day")

    }



}


fun IsValid(Age:Int=0){


    when{
        Age<18-> println("Not Eligible")
        Age in 18..99 -> println("Yeah You can Vote")
        else-> println("Take a rest Now")
    }


}


fun printVowel(x:Char='a'){

   when(x){
       //for the small charecters
       'a'-> println(" is a Vowel")
       'e'-> println(" is a Vowel")
       'i'-> println(" is a Vowel")
       'o'-> println(" is a Vowel")
       'u'-> println(" is a Vowel")

       //for the Capital charecters
       'A'-> println(" is a Vowel")
       'E'-> println(" is a Vowel")
       'I'-> println(" is a Vowel")
       '0'-> println(" is a Vowel")
       'U'-> println(" is a Vowel")
       else-> println("Not a Vowel")
   }
}


fun Calcu(a:Int,b:Int,Operation:String){



    when(Operation){
        "+"-> println(a+b)
        "-"-> println(a-b)
        "x"-> println(a*b)
        "/"-> println(a/b)
        "%"-> println(a%b)
        else-> println("Invalid Operation")
    }




}
fun AgeClassifire(Age:Int){


    when{
        Age in 1..12-> println("Child")
        Age in 13..19-> println("Teen")
        Age in 20..59-> println("Adult")
        Age in 60..90-> println("Senior")
        Age>100-> println("Age Out of Life Range")


    }
}



fun Check(Number:Int){


    when{

        Number==0-> println("Number is Zero")
        Number%2==0-> print("$Number is Even")
        else-> print("$Number is Odd")



    }
}

fun Traffic(Input:String){
    when(Input){

        "red"-> println("Stop")
        "Green"-> println("Goo")
        "Yellow"-> println("Be ready")
        else-> println("Invalid Input")



    }
}


fun Temprature(Temp:Int){

    when{
        Temp in 0..10-> println("Cold")
        Temp in 11..25-> println("warm")
        Temp>25-> println("Hot")
    }

}



fun main(){

    var x= 4 downTo 1
    println(x)

    var y=1..10 step 2
    println(y)
}

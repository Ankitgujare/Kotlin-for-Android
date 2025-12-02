package Revision

fun GetGrade(Score:Int):String{
    return when{
        Score>=90->"A"
        Score>=80->"B"
        Score>=70->"C"
        Score>=60->"D"
        else->"F"
    }
}


fun main(){
    // when as a Expression

    var gender="Male";
    val Gender=when(gender){
        "Male"->"Male"
        "Female"->"Female"
        else->"Other"
    }


  //When as a expession without subject

//    var gen=Male()
//   var g= when{
//
//        gen is Male->"Male"
//        gen is Female->"Female"
//        else->"Other"
//    }





    var n=1;

    var ans=when(n){
        1->"One"
        2->"Two"
        else->"None of thm"
    }



    var a=11
    var result=when(a){
        in 1..10->"In range"
        !in 1..10->"Out of range"
        else->"Invalid Range"
    }


    var age=61
    var prefrence =when{
     age<13->"Child"
     age in 13..19->"TeenAger"
     age in 20..59->"Adult"
        else->"Older"


    }


   var Result= GetGrade(44)
    println(Result)









}
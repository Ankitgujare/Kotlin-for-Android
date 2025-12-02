package Revision

fun main() {
    // All about loops

//    for (i in 1..10){
//        println(i)
//    }

    var sum=0;
    for (i in 10 downTo 1 step 2 ){
       sum+=i;
    }
    print(sum)
}
package function


fun calSum(vararg x:Int):Int{
    var sum=0
    for (i in x){
        sum+=i
    }
    return sum
}



fun main() {
    println(calSum(1,2,3,4,5))
}
package oops

import StudentInfo

class Add(var n1:Int,var n2:Int){

    var Ans:Int = 0
        get() = n1+n2
}


class Ex {

    private var _str: String = "Hi"

    var str: String
        get() = _str
        set(value) {
            _str = value
        }
}





















class Demo(){

    var counter=0
        set(value) {
            field=value
        }



}





class count{

    var Counter=0
        set(value) {
            field=value+1
        }




}




fun main(){

var s1=count()
    s1.Counter=100
    println( s1.Counter)
}
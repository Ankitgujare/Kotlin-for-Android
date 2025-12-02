import java.awt.geom.Area
import java.security.MessageDigestSpi

//Default Parameter
fun Add(a:Int=100,b:Int=20)=a+b


//Function with return type

fun Sub(a:Int=10,b:Int=2):Int{
    var Ans:Int=a-b
    return Ans
}
//Named arguments



fun Studentinfo(name:String,RollNumber:Int){
    println("RollNumber is $RollNumber and Name is $name")
}


fun AreaCircle(Radius:Int)=3.14*Math.sqrt(Radius.toDouble())


fun Addition(n1:Int,n2:Int)=n1+n2




//Lamda Expression




fun say(Message:String):String{
    return Message;
}

var say={Message:String->Message}
var Sub={a:Int,b:Int->a-b}
var Multiply={a:Int,b:Int->a*b}



fun lamdaExample(){
    var Number= listOf(1,-2,3,-4,5,6)

    var Positive=Number.filter({x->x>0})

    var IsNegative=({x:Int->x<0})
    val Negative=Number.filter(IsNegative)
    println(Positive)
    println(Negative)




}





fun LamdaExample2(){

    var Number= listOf(1,-2,3,-4,5,6)


    var double=Number.map({x->x*2})
    var Tripled={x:Int->x*3}
    var triple=Number.map(Tripled)


    println("Original List $Number")
    println("Doubled $double")
    println("Tripled $triple")

}




    var info:(String)->String={name-> name }
    var add:(Int,Int)->Int={a,b->a+b}
    var StudentInfo:(String,Int,String)->(String)={Name,roll,Branch->"the student info is $Name, $roll, $Branch"}
    var Substract:(Int,Int)->(Int)={a,b->a-b}








fun main(){


    println(info("Kaka"))
    println(StudentInfo("Rohan",101,"ME"))
   var Ans= Substract(30,12)
    println(Ans)



}
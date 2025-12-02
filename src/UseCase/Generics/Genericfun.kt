package UseCase.Generics


fun main(){
    println(getValues(121))
    println(getValues("Apple"))

    pair(1,"Hellow")
    pair('a',121)

    pair1(1,0.2,"Hellow")
}


fun<T>getValues(value:T)=value

fun<A,B> pair(a:A,b:B){
    println("pair of $a  $b")
}


fun<A,B,C> pair1(a:A,b:B,c:C){
    println("pair of $a  $b  $c")
}

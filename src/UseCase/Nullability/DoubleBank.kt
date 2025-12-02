package UseCase.Nullability

fun main(){
    getData(name="Aman")
    getData(name = null)
}

fun getData(name:String?){

    println(name!!.length)
}

//Double Bank Operator
//when Name is Null it will throw Null Pointer exception
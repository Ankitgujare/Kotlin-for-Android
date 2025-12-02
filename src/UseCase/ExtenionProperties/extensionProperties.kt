package UseCase.ExtenionProperties


fun main() {
    val name="AnkitGujare"
    println(name.longOrShort)
    val email="ankitgujare@gmail.com"
    println(email.isValid)
    var n=17
    println(n.isEven)


    val x="a"
    println(x.lastChar)
    println()
}
val String.longOrShort:String
    get() =if(length>10)"Long"  else "short"


val String.isValid:String
    get() = if (this.contains("@"))"Valid email" else "Invalid email"


val Int.isEven:String
    get()=if(this%2==0)"Even" else "Odd"



val String.lastChar:Char
    get()=if (length>0) this.get(length-1) else '0'


val String?.isNullOrEmptySafe:String
    get() = if (this?.isNotBlank()==true) "$this" else "null"
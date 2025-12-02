package UseCase.EnumExample



//1. Create a simple enum class
//Create an enum class called Color with values: RED, GREEN, BLUE.
//Write a program that prints each color using values().

enum class  Color{
    RED,GREEN,BLUE
}


//2. Get name and ordinal
//Given the enum:
//enum class Size { SMALL, MEDIUM, LARGE }
//Print:
//The name of each constant
//The ordinal of each constant


enum class Size{ SMALL,MEDIUM,LARGE }


//3. Use enum in when expression
//Create an enum Direction { NORTH, SOUTH, EAST, WEST }
//Write a function that takes a Direction and prints a message like:
//“You are heading north”
//etc.

interface Moving{

    fun movingTo()

}

enum class Dirrection:Moving{
    NORTH{
        override fun movingTo() {
            println("You are Moving to North")
        }
    } ,
    WEST{
        override fun movingTo() {
            println("You are Moving to West")
        }
    },
    SOUTH{
        override fun movingTo() {
            println("You are Moving to South")
        }

    },
    EAST{
        override fun movingTo() {
            println("You are Moving to East")
        }
    }


}


//4. Enum with properties
//Create an enum Day with a Boolean property isWeekend.
//Set true for Saturday + Sunday.
//Write a function that prints
//“Weekend” or
//“Weekday”


enum class DAY(val isWeekend:Boolean){

    MONDAY(false),
    TUESDAY(false),
    WEDNESDAY(false),
    THUSDAY(false),
    FRIDAY(false),
    SATURDAY(true),
    SUNDAY(true)

}


fun isWeekend(day: DAY){
    if (day.isWeekend){
        println("Is Weekend")
    }else{
        println("Week Day")
    }
}

fun main(){

    //Q1
    for (colors in Color.entries.toTypedArray()){
        println(colors)
    }

    //Q2
    val sizes=Size.entries
    println(sizes)
    //Ordinal
    var listofSizes= listOf(sizes)

    //entries return us the List of Constants In Order they have arranged
    for (size in Size.entries){
        println("Name is ${size.name} and the Ordinal is ${size.ordinal}")

    }

    println("Using an entries")
    println(Size.entries)


    //Q3
    //We can aslo create a puzzle using such Implementation
    val CurrentDirrection=Dirrection.WEST
    when(CurrentDirrection){
    Dirrection.NORTH->Dirrection.NORTH.movingTo()
    Dirrection.SOUTH->Dirrection.SOUTH.movingTo()
    Dirrection.EAST->Dirrection.EAST.movingTo()
    else->Dirrection.WEST.movingTo()
    }



    //Q4
    var day=DAY.SUNDAY
    isWeekend(day)







}

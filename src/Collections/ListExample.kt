package Collections

fun main() {

    //Read Only or ImmutableList
    var MyList= listOf(1,2,100,4,5,6,7)
    println(MyList.first())
    println(MyList.last())
    MyList.forEach {element->
        print("${2*element}  ")
    }

    println(MyList.get(2))
    println("the size is :->${MyList.size}")

    if (MyList.isEmpty()){
        println("List is Empty")
    }else{
        println("Not Empty")
    }

    if (MyList.isNotEmpty()){
        println("List is not Empty")
    }

    if (MyList.isNullOrEmpty()){
        println("The List is either Null or Empty")
    }



   val x:Int= MyList.indexOf(2)
    println(x)

    //Another type of List is MutableListof()
    val newList= mutableListOf(3,4,12,6,7,8,9,10)
    println("The mutableType of List is $newList")
    newList+=300
    println(newList)
    MyList+=888
    println(MyList)
    newList.addAll(4, listOf(5,5,5,5,5,5))
    println(newList)


    println("------------------------------addAll-------------------------------")
    val x1= mutableListOf(1,2,3,4,8)
    x1.addAll(4, listOf(77,7,7,7))
//
//    x1.forEach { element->
//        println("${element} and the Index is ${x1.indexOf(element)}")
//
//    }

    //  1 2 3 4 7 7 7 7 8
    x1.forEach{element->
        println("$element  --> ${x1.indexOf(element)}")
    }


    x1.forEachIndexed{index,element->
        println("$element --->Index$index")
    }







}
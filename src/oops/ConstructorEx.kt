package oops


class parent(Name:String){
    var Children:MutableList<parent> = mutableListOf();

    constructor(name:String,Parent:parent):this(name){
        Parent.Children.add(this)
    }




}


class Owner(val pets:MutableList<pets> = mutableListOf())

class pets{

    constructor(owner:Owner){
        this
    }



}


fun main(){




}
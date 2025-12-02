package UseCase.Generics

fun main() {

    var vehicle=Vehicle(car=Caar())
    var car=vehicle.getValue()
    car.start()
}


class Caar{
    fun start()="started an engine"
}
class Vehicle<T>(
  private val car:T
){
    fun getValue():T=car
}
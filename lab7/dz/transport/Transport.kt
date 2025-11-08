package lab7.dz.transport

open class Transport (
    val name: String,
    var speed: Int,
    var capacity: Int
){
    fun describe(){
        println("Транспорт: $name \nСкорость: $speed \nВместимость: $capacity")
    }
    open fun move(){
        println("$name двигается неизвестным способом.")
    }
    open fun specialAbility(){
        println("$name не имеет способности.")
    }
}
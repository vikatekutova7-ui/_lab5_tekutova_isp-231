package lab7.dz.transport

class Boat(speed: Int,capacity: Int): Transport("Лодка",speed,capacity){
    override fun move() {
        println("$name плывёт по воде")
    }
    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}
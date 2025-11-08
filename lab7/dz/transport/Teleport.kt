package lab7.dz.transport

class Teleport(speed: Int, capacity: Int): Transport("Телепорт",speed,capacity){
    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }
    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}
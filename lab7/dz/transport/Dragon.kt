package lab7.dz.transport

class Dragon(speed:Int,capacity: Int): Transport("Дракон",speed,capacity){
    override fun move() {
        println("$name летит высоко над землёй")
    }
    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}
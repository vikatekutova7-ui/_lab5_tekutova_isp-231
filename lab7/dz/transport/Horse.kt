package lab7.dz.transport

class Horse(speed: Int,capacity: Int): Transport("Лошадь",speed,capacity){
    override fun move(){
        println("$name скачет по равнинам")
    }
    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}
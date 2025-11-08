package lab7.dz.transport
fun main() {
    val transports = listOf<Transport>(
        Horse(45,3),
        Dragon(70,6),
        Boat(80,5),
        Teleport(99,6)
    )
    for (transport in transports){
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
}

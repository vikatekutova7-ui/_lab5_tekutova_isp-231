package lab7.pets

class Eagle(name: String) : Pet(name = name, speed = 250, maxHealth = 50){
    var flightHeight: Int = 4
    override fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("$name своим острым взглядом видит всё далеко")
    }

    override fun makeSound() {
        println("$name кричит.")
    }
}
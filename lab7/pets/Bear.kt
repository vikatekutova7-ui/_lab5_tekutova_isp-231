package lab7.pets

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550){
    var strength: Int = 350
    override fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("У $name силушка богатырская - $strength")
    }

    override fun makeSound() {
        println("$name рычит")
    }
}
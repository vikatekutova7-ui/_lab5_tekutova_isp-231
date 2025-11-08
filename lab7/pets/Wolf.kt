package lab7.pets

class Wolf(name: String) : Pet(name = name, speed = 100, maxHealth = 250) {
    var packSize: Int = 5
    override fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("У $name размер стаи - $packSize")
    }

    override fun makeSound() {
        println("$name воет.")
    }
}
package lab7.pets

class Cat(name: String) : Pet(name = name, speed = 80, maxHealth = 150){
    var stealthLevel: Int = 90
    override fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("Наш $name очень скрытный ($stealthLevel скрытность!) и тихий!")
    }

    override fun makeSound() {
        println("$name мяукает.")
    }
}
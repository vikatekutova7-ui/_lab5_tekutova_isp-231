package lab5.dz

class Weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"
    fun showInfo() {
        println("Имя: ${name} \nУрон: ${damage} \nПрочность: ${durability} \nТип: ${type}")
    }

    fun use() {
        durability -= 10
        if (durability > 0) {
            println("Прочность уменьшена на 10, теперь прочность: $durability")
        } else {
            println("Оружие сломано!")
        }
    }

    fun upgrade(bonus: Int) {
        damage += bonus
        println("Ваш урон увеличен на $bonus, теперь он: $damage")
    }
}
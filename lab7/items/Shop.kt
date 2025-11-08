package lab7.items

import lab7.items.Item

fun main() {
    val sword = Item(name = "Меч", price = 45000)
    val potion = Item(name = "Зелье маны", price = 350)
    sword.displayInfo()
    potion.displayInfo()
}

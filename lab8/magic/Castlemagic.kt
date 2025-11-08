package lab8.magic

fun main() {
    val fireWall = Spell(name = "Огненная Стена", width = 5, height = 3, symbol = "\uD83D\uDD25")
    fireWall.cast()
    val iceSheet = Spell(name = "Ледяной щит", size = 4, symbol = "\u2744\uFE0F")
    iceSheet.cast()
//    val spell = Spell()
//    spell.cast()
    println(fireWall.area())
    println(iceSheet.area())
//    println(spell.area())
    println(fireWall.description())
    val fireball = Spell(name = "Огненный шар", width = 3, height = 3, symbol = "\uD83D\uDD25")
    val heal = InstantSpell(name = "Лечение", symbol = "\uD83D\uDC9A", power = 5)
    println("Заклинание: ${fireball.name}")
    println("Символ: ${fireball.symbol}")
    println("Длится: ${fireball.duration} сек")
    println("\nМгновенное заклинание: ${heal.name}")
    println("Символ: ${heal.symbol}")
    println("Сила: ${heal.power}")
    println("Длится: ${heal.duration} сек")
}
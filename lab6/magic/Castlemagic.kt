package lab6.magic

fun main() {
    val fireWall = Spell(name = "Огненная Стена", width = 5, height = 3, symbol = "\uD83D\uDD25")
    fireWall.cast()
    val iceSheet = Spell(name = "Ледяной щит", size = 4, symbol = "\u2744\uFE0F")
    iceSheet.cast()
    val spell = Spell()
    spell.cast()
    println(fireWall.area())
    println(iceSheet.area())
    println(spell.area())
    println(fireWall.description())
}
package lab8.characters

class NPC(
    name: String,
    hp: Int = 100,
    stixia: String = "Нейтральный",
    val faction: String = "Городские жители",
    val hasQuest: Boolean = false
) : GameCharacter(name, hp, stixia) {
    fun giveQuest(): String {
        return if (hasQuest) {
            "$name предлагает вам квест"
        } else {
            "$name не имеет заданий для вас"
        }
    }

    fun trade() {
        println("$name открыл торговлю")
    }
}
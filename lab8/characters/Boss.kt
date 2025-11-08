package lab8.characters

import lab7.characters.Enemy

class Boss(
    name: String,
    hp: Int,
    stixia: String,
    val phaseCount: Int = 3,
    val isFinalBoss: Boolean = false
) : Enemy(name, hp, stixia){
    fun dropLoot(): String {
        return if (isFinalBoss) {
            "Легендарные предметы"
        } else {
            "Эпические предметы"
        }
    }
    fun startPhase(phaseNumber: Int) {
        require(value = phaseNumber in 1..phaseCount) { "Неверный номер фазы" }
        println("$name активирует фазу $phaseNumber!")
    }
}
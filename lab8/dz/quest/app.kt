import lab8.dz.quest.Quest
import lab8.dz.quest.QuestType
fun main() {
    val quests = listOf(
        Quest("Тайна древнего храма", 5, 500, "Средний", QuestType.EXPLORE),
        Quest("Охота на разбойников", 3, 300, "Низкий", QuestType.ELIMINATION),
        Quest("Доставка магического артефакта", 4, 1000, "Средний", QuestType.DELIVERY),
        Quest("Защита королевского посла", 6, 1500, "Высокий", QuestType.ESCORT)
        )
    for (quest in quests){
        quest.describe()
        quest.printInfo()
        println()
    }
    println("ИССЛЕДОВАТЕЛЬСКИЕ КВЕСТЫ ")
    type(quests)
}
fun type(quest: List<Quest>){
    for (q in quest){
        if (QuestType.EXPLORE == q.questType){
            q.describe()
        }
    }
}
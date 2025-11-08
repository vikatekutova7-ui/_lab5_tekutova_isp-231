package lab8.dz.Trader

import lab8.world.Quest
import lab8.world.QuestType

class Trader {
    private val quests: MutableList<Quest> = mutableListOf()
    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен")
    }
    fun showAvailableQuests() {
        if (quests.isEmpty()) {
            println("Нет квестов")
            return
        }
        quests.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title}")
        }
    }
    fun giveQuest(index: Int): Quest? {
        return if (index in 1..quests.size) {
            quests[index - 1]
        } else {
            null
        }
    }
    fun removeQuest(index: Int) {
        if (index in 1..quests.size) {
            quests.removeAt(index - 1)
        }
    }
    fun start() {
        while (true) {
            println("\n1. Добавить квест")
            println("2. Показать квесты")
            println("3. Взять квест")
            println("4. Выйти")
            print("Выбор: ")

            when (readLine()) {
                "1" -> {
                    val quest = createQuest()
                    addQuest(quest)
                }
                "2" -> showAvailableQuests()
                "3" -> {
                    showAvailableQuests()
                    if (quests.isNotEmpty()) {
                        print("Номер квеста: ")
                        val index = readLine()?.toIntOrNull() ?: 0
                        val quest = giveQuest(index)
                        if (quest != null) {
                            println("Вы взяли: ${quest.title}")
                            removeQuest(index)
                        } else {
                            println("Неверный номер")
                        }
                    }
                }
                "4" -> break
                else -> println("Неверный выбор")
            }
        }
    }
    private fun createQuest(): Quest {
        print("Название: ")
        val title = readLine() ?: "Без названия"
        print("Длительность: ")
        val duration = readLine()?.toIntOrNull() ?: 1
        print("Награда: ")
        val reward = readLine()?.toIntOrNull() ?: 100
        print("Сложность: ")
        val difficulty = readLine() ?: "Средний"
        return Quest(title, duration, reward, difficulty, QuestType.EXPLORE)
    }
}
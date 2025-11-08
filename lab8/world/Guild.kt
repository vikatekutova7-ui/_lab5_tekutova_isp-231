package lab8.world

import lab7.world.Contract
import lab7.world.Mission
import lab7.world.Quest
import lab7.world.SpecialOperation

fun main() {
    val quest = Quest("Oxota", 2, 3400, "easy")
    quest.printInfo()
    val quest1 = Quest(title = "Побег из замка", duration = 5, reward = 700, difficulty = "Сложный")
    quest1.printInfo()
    println("Квест сложный? ${quest1.isHard()}")
    val quest3 = Quest(title = "Охота", duration = 2, reward = 300, difficulty = "Средний")
    println (quest3.goldPerHour())
    val quest2 = Quest(title = "Рыбалка", duration = 0, reward = 500, difficulty = "Лёгкий")
    println (quest2.goldPerHour())
    val quest4 = Quest(title = "Поиск артефакта", duration = 3, reward = 800, difficulty = "Средний")
    val contract = Contract(title = "Защита каравана", clientName = "Гильдия купцов", taskDescription = "Oхрана груза", reward = 1200)
    val specialOp = SpecialOperation (title = "Операция 'Тень'", reward = 2500, requiredClearance = 2, isCovert = true)
    println("Информация о квесте:")
    println("Название: ${quest4.title}, Награда: ${quest4.reward}")
    println("\nИнформация о контракте: ")
    println("Название: ${contract .title}, Заказчик: ${contract .clientName}")
    println("\nИнформация о спецоперации:")
    println("Название: ${specialOp.title}")
    specialOp.showReward()
    val missions = listOf<Mission>(
        Quest(title = "Охота на монстров", duration = 3, reward = 600, difficulty = "Средний"),
        SpecialOperation(title = "Ночной рейд", reward = 1500, requiredClearance = 2, isCovert = true),
        Contract(
            title = "Сопровождение каравана",
            clientName = "Гильдия Торговцев",
            taskDescription = "Доставить груз через лес",
            reward = 800,
            isUrgent = true
        ))
    for (mission in missions) {
        mission.describe()
        println("Высокая награда? ${if (mission.isHighReward()) "Да" else "Нет"}")
        println ()
    }
    val escortQuest = Quest(
        title = "Сопроводи торговца до деревни",
        duration = 4,
        reward = 120,
        difficulty = "Средний",
        questType = QuestType.ESCORT
    )
    escortQuest.printInfo()
}
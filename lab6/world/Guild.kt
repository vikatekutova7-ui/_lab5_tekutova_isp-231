package lab6.world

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
}
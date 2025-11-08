package lab6.dz

class Enemy(
    val name: String = "",
    var hp: Int = 0,
    val stixia: String = ""
) {
        fun takeDamage(amount: Int){
        println("Герой $name получает $amount урон")
        hp-=amount
        if (hp<=0){
            hp = 0
        }
        println("Осталось здоровья: $hp")
    }
    fun isStrong(): Boolean{
        return  hp>100
    }
    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное здоровье"
        }
        return when {
            hp <= 50 -> "Низкий"
            hp >= 150 -> "Средний"
            else -> "Высокий"
        }
    }
    fun calculatePower(): Int{
        val aggresionLevel = 2
        return hp*aggresionLevel
    }
}
package lab5

class Enemy {
    var name: String = "Враг"
    var hp: Int = 50
    var stixia: String = "Огонь"
    fun takeDamage(amount: Int){
        println("Герой $name получает $amount урон")
        hp-=amount
        if (hp<=0){
            hp = 0
        }
        println("Осталось здоровья: $hp")
    }
}
package lab5

class Hero {
    var name: String = "None"
    var gender: String = "None"
    var role: String = "Brodyaga"
    var hp: Int = 100
    var mp: Int = 50
    var level: Int = 0
    var stixia: String = "None"
    fun sayHello(){
        println("Я - $name, мой путь только начинается!")
    }
    fun showStats(){
        println("Имя: $name Класс: $role НР: $hp МР: $mp Уровень: $level Стихия: $stixia")
    }
    fun meditate(){
        println("$name медитрует...")
        mp+=20
        println("Мана восстановлена! Текущая мана: $mp")
    }
    fun takeDamage(amount: Int){
        println("$name получает $amount урон!")
        hp -= amount
        if (hp<0) {
            hp=0
        }
        println("Осталось здоровья: $hp")
        if (hp<=0){
            die()
        }
    }
    fun  castSpell(){
        repeat(times =10){
            if (mp <= 0){
                println("Мана равна 0, магия запрещена")
            }
            else{
                mp-=10
                println("Герой применяет магию Осталось: $mp")
            }
        }
    }
    fun heal(){
        if (mp <=0){
            println("Недостаточно маны! У вас только $mp")
        }
        else{
            hp+=10
            mp-=10
            println("Лечусь! Восстановлено здоровье, потрачено 10 маны.")
            println("Здоровье: $hp Мана: $mp")
        }
    }
    fun greet(name: String){
        println("Привет, $name!")
    }
    fun die(){
        println("Герой умер")
    }
    fun attack(enemy: Enemy,damage: Int){
        println("$name атакует врага ${enemy.name}")
        enemy.takeDamage(damage)
    }
    fun castSpellOn(enemy: Enemy,spellName: String,damage: Int){
        println("$name использует заклинание '$spellName' против ${enemy.name}!")
        if (stixia == enemy.stixia){
            println("Стихии совпадают! Урон снижен.")
            val reducedDamage = damage / 2
            enemy.takeDamage(reducedDamage)
        }
        else {
            enemy.takeDamage(damage)
        }
        mp-=10
        if (mp<0) mp=0
        println("Осталось маны: $mp")
    }
    fun duel(opponent: Hero){
        println("Дуэль между $name и ${opponent.name} начинается!")
        println("$name атакует первым!")
        opponent.takeDamage(15)
        println("${opponent.name} отвечает!")
        this.takeDamage(15)
        println("Дуэль завершена")
        println("Состояние героев: ")
        this.showStats()
        opponent.showStats()
    }
}
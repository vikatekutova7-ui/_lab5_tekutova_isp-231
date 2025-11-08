package lab6.dz
fun main() {
    //1
    val item1 = Item("Меч","Оружие",5200)
    val item2 = Item("Доспехи","Броня")
    item1.printInfo()
    item2.printInfo()
    //2
    val location1 = Location("Замок","Высокий",43)
    location1.printInfo()
    println("Опасно? ${location1.isDangerous()}")
    //3
    val hero1 = Hero("Рапунцель",level = 4)
    val spell1 = Spell("Сковородка",4,4)
    println(hero1.canCast(spell1))
    //4
    val enemy1 = Enemy("Враг",40)
    println("Мощь: ${enemy1.calculatePower()}")
}

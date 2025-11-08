package lab7.dz.artifact

class Weapon(name: String,power: Int, rarity: String,val damageType: String, val isTwoHanded: Boolean): MagicItem(name,power,rarity){
    override fun describe() {
        super.describe()
        println("Тип урона: $damageType \nДвуручное: ${if (isTwoHanded) "Да" else "Нет"}")
    }

    override fun use() {
        println("Наносит $damageType урон силой $power")
    }
}
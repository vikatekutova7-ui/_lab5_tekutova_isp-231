package lab7.dz.artifact

class Potion(name: String,power: Int, rarity: String,val effectDuration: Int, val isConsumable: Boolean): MagicItem(name,power,rarity){
    override fun describe() {
        super.describe()
        println("Длительность эффекта: $effectDuration сек \nОдноразовое: ${if (isConsumable) "Да" else "Нет"}")
    }
    override fun use() {
        if (isConsumable){
            println("$name использовано. (одноразовое)")
        }
        else{
            println("$name использовано не до конца. (многоразовое)")
        }
    }
}
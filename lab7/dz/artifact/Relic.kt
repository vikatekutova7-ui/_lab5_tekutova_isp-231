package lab7.dz.artifact

class Relic(name: String,power: Int, rarity: String,val origin: String, var charges: Int): MagicItem(name,power,rarity){
    override fun describe() {
        super.describe()
        println("Происхождение: $origin \nЗарядов: $charges")
    }

    override fun use() {
        charges--
        println("$name использована. Осталось зарядов: $charges")
    }
}
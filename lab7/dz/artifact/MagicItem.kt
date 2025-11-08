package lab7.dz.artifact

open class MagicItem(
    val name: String,
    var power: Int,
    val rarity: String
){
    open fun describe(){
        println("Артефакт: $name \nСила: $power \nРедкость: $rarity")
    }
    open fun use(){
        println("Артефакт $name использован")
    }
}
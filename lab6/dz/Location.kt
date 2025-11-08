package lab6.dz

class Location (
    val name: String = "Неизвестное",
    val dangerLevel: String = "Неизвестно",
    var requiredLevel: Int = 0
){
    fun isDangerous(): Boolean{
        return dangerLevel == "Высокий"
    }
    fun printInfo(){
        println("Локация: $name \nСложность: $dangerLevel \nУровень: $requiredLevel")
    }
}
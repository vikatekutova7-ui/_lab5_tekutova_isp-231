package lab7.dz.artifact
fun main() {
    val weapon = Weapon("Волшебный кинжал",60,"Rare","магия",false)
    val potion = Potion("Зелье",65,"Common",90,true)
    val relic = Relic("талисман ведьмы",60,"Epic","демоническое",6)
    val artifacts = listOf<MagicItem>(weapon,potion,relic)
    for (artifact in artifacts){
        artifact.describe()
        artifact.use()
        println()
    }
}

package lab8.dz.quest

open class Mission (
    var title: String,
    var reward: Int
){
    open fun describe() {
        println("Миссия: $title, Награда: $reward монет")
    }

    fun isHighReward(): Boolean {
        return reward > 1000
    }
}

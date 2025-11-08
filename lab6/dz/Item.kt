package lab6.dz

class Item {
    val name: String
    val type: String
    var value1: Int
    constructor(name: String,type: String,value1: Int){
        this.name = name
        this.type = type
        this.value1 = value1
    }
    constructor(name: String,type: String) : this(name,type,0)
    fun printInfo(){
        println("Название предмета: $name \nТип предмета: $type \nСтоимость предмета: $value1")
    }
}
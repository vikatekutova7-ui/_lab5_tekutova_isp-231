package lab6.items

class Item(
    val name: String,
    val price: Int
) {

    fun displayInfo() {
        println("Товар: $name, Цена: $price")
    }
}
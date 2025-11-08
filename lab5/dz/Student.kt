package lab5.dz

class Student {
    var name: String = "Неизвестный"
    var age: Int = 0
    fun init(name: String, age: Int) {
        this.name = name
        this.age = age
        println("Создан студент")
    }

    fun introduce() {
        println("Меня зовут $name, мне $age лет")
    }

    fun haveBirthday() {
        age += 1
        println("$name празднует день рождения! Теперь ему $age лет")
    }
}
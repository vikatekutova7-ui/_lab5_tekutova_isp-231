package lab5.dz

fun main() {
    //1
    val gun = Weapon()
    gun.name = "Оружие Пистолет"
    gun.damage = 16
    gun.durability = 101
    gun.type = "Редкое"
    gun.showInfo()
    gun.use()
    gun.upgrade(30)
    //2
    val student = Student()
    student.init("Вика", 17)
    student.introduce()
    student.haveBirthday()
    //3
    val student1 = Student()
    student1.init("Даша", 19)
    val student2 = Student()
    student2.init("Миша", 20)
    val group = Group()
    group.init("ИСП-231")
    group.addStudent(student1)
    group.addStudent(student2)
    println()
    group.listStudents()
    println()
    group.celebrateBirthdays()
    println()
    group.listStudents()
    //4
    val geometry = GeometryCalculator()
    println("=== ПРЯМОУГОЛЬНИКИ ===")
    geometry.rectangleInfo(6, 5)
    println()
    geometry.rectangleInfo(3, 4)
    println("=== ТРЕУГОЛЬНИКИ ===")
    geometry.triangleInfo(3, 8, 6)
    println()
    geometry.triangleInfo(5, 5, 5)
    println()
    geometry.triangleInfo(2, 3, 4)
    println("=== ОКРУЖНОСТИ ===")
    geometry.circleInfo(5)
    println()
    geometry.circleInfo(10)
}
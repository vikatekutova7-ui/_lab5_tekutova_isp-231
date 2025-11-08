package lab5

fun main() {
    val number: Int = 0
    println(number)
    val naruto: Hero = Hero()
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана: ${naruto.mp}")
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto.mp = 150
    naruto.stixia = "Ветер"
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана: ${naruto.mp}")
    val sasuke = Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шиноби-отступник"
    sasuke.hp = 120
    sasuke.mp = 180
    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role} \nЗдоровье: ${sasuke.hp} \nМана: ${sasuke.mp}")
    val godgo = Hero()
    godgo.name = "Годжо Сатору"
    godgo.gender = "Мужской"
    godgo.role = "Маг проклятий"
    godgo.hp = 160
    godgo.mp = 300
    println("Имя: ${godgo.name} \nПол: ${godgo.gender} \nКласс: ${godgo.role} \nЗдоровье: ${godgo.hp} \nМана: ${godgo.mp}")
    val hero = Hero()
    print("Введите имя героя: ")
    hero.name = readln()
    print("Введите пол героя: ")
    hero.gender = readln()
    print("Введите класс героя: ")
    hero.role = readln()
    print("Введите здоровье героя: ")
    hero.hp = readln().toInt()
    print("Введите ману героя: ")
    hero.mp = readln().toInt()
    print("Введите уровень героя: ")
    hero.level = readln().toInt()
    print("Введите стихию героя: ")
    hero.stixia = readln()
    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role} \nЗдоровье: ${hero.hp} \nМана: ${hero.mp} \nУровень: ${hero.level} \nСтихия: ${hero.stixia}")
    hero.sayHello()
    hero.showStats()
    hero.meditate()
    hero.takeDamage(amount = 50)
    hero.castSpell()
    hero.heal()
    val hero1 = Hero()
    hero1.greet(hero1.name)
    hero1.greet("Наруто")
    hero.takeDamage(30)
    hero.takeDamage(20)
    val orochimaru = Enemy()
    orochimaru.name = "Орочимару"
    orochimaru.stixia= "Ветер"
    naruto.showStats()
    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
    naruto.attack(orochimaru,25)
    val kakashi = Hero()
    kakashi.name = "Какаши"
    kakashi.role = "Шиноби"
    kakashi.stixia= "Молния"
    kakashi.mp = 100
    naruto.castSpellOn(orochimaru,"Расенган", 30)
    naruto.duel(kakashi)
}
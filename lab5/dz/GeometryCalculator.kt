package lab5.dz

class GeometryCalculator {
    private val PI = 3.14
    fun rectangleInfo(width: Int, height: Int) {
        val p = 2 * (width + height)
        val square = width * height
        println("Прямоугольник: $width x $height")
        println("Периметр: $p")
        println("Площадь: $square")
        if (p == square) {
            println("Удивительно! Периметр равен площади!")
        }
    }

    fun triangleInfo(a: Int, b: Int, c: Int) {
        val p = a + b + c
        println("Треугольник со сторонами: $a, $b, $c")
        if (a * a + b * b == c * c) {
            println("Это прямоугольный треугольник!")
        } else {
            println("Это не прямоугольный треугольник")
        }
        println("Периметр: $p")
    }

    fun circleInfo(radius: Int) {
        val length = 2 * PI * radius
        val square = PI * radius * radius
        println("Окружность с радиусом: $radius")
        println("Длина окружности: $length")
        println("Площадь круга: $square")
    }
}
import kotlin.math.*
fun main() {
try {
        println("Введите координаты первого прямоугольника:")
        print("x1 = ")
        val x1 = readLine()!!.toDouble()
        print("y1 = ")
        val y1 = readLine()!!.toDouble()
        print("x2 = ")
        val x2 = readLine()!!.toDouble()
        print("y2 = ")
        val y2 = readLine()!!.toDouble()
        println("\nВведите координаты второго прямоугольника:")
        print("x3 = ")
        val x3 = readLine()!!.toDouble()
        print("y3 = ")
        val y3 = readLine()!!.toDouble()
        print("x4 = ")
        val x4 = readLine()!!.toDouble()
        print("y4 = ")
        val y4 = readLine()!!.toDouble()
        val left1 = min(x1, x2)
        val right1 = max(x1, x2)
        val bottom1 = min(y1, y2)
        val top1 = max(y1, y2)
        val left2 = min(x3, x4)
        val right2 = max(x3, x4)
        val bottom2 = min(y3, y4)
        val top2 = max(y3, y4)
        // Находим границы пересечения
        val left = max(left1, left2)
        val right = min(right1, right2)
        val bottom = max(bottom1, bottom2)
        val top = min(top1, top2)
        // Вычисляем площадь
        val area = when {
            right > left && top > bottom -> (right - left) * (top - bottom)
            else -> 0.0
        }
        println("\nПлощадь пересечения = $area")
}catch (e:NumberFormatException){
    println("НЕверный формат данных")
}
}
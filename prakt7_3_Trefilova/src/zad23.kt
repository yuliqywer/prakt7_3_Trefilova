fun main(){
    try {
        print("Введите x: ")
        var x = readLine()!!.toInt()
        print("Введите у: ")
        var y = readLine()!!.toInt()
        print("Введите номер графика(а-d): ")
        var variant = readLine()
        var result = when(variant){
            "a" -> when{
                x in -3..1 && y in -1..1 -> "ПРинадлежит области а"
                else -> "Не принадлежит области а"
            }
            "b" -> when{
                x in -1..1 && y in -2..2 -> "Принадлежит области b"
                else -> "Не принадлежит области b"
            }
            "c" -> when{
                x in -1..1 && y in -1..2 -> "Принадлежит области c"
                else -> "Не принадлежит области c"
            }
            "d" -> when{
                x in -2..1 && y in -2..1 -> "Принадлежит области d"
                else -> "Не принадлежит области d"
            }
            else -> "Ошибка"
        }
        print("$result")
    }catch (e:NumberFormatException){
        println("НЕверный формат данных")
    }
}
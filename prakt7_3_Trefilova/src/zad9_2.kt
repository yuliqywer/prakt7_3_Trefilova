fun main(){
    try {
        println("Введите число k: ")
        var k = readLine()!!.toDouble()
        println("Введите число l: ")
        val l = readLine()!!.toDouble()
        println("Введите число n: ")
        val n = readLine()!!.toDouble()
        print("Введите число m: ")
        val m = readLine()!!.toDouble()
        when {
            k == 0.0 -> {
                println("k не может быть нулем (на ноль делить нельзя)")
                return
            }
        }
        val result = when {
                l % k == 0.0 && n % k == 0.0 && m % k == 0.0 -> true
                else -> false
            }
        when (result) {
            true -> println("Число $k является делителем всех чисел ($l, $n, $m)")
            false -> println("Число $k НЕ является делителем всех чисел")
        }
    }catch (e:NumberFormatException){
        println("Неверный формат данных");
    }
}
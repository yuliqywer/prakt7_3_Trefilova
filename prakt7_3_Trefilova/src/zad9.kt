fun main(){
    try{
        println("Введите сторону а: ")
        var a = readLine()!!.toDouble()
        if (a>=0) {
            println("Введите сторону в: ")
            var b = readLine()!!.toDouble()
            if (b>=0){
                val per = 2*(a+b)
                val plo = a*b
                val d = Math.sqrt((a*a)+(b*b))
                println("Периметр: $per \nПлощадь: $plo \nДлина диагонали: %.2f".format(d))
            }else{
                println("Неверная сторона b")
            }
        }
        else{
            println("Неверная сторона а")
        }

    }catch (e:NumberFormatException){
        println("Неверный формат данных");
    }
}
fun main() {
    try {
        // Константы
        val plotnost = 7.9
        val molarMass = 56.0
        val nA = 6.02*Math.pow(10.0, 23.0)
        println("Введите объем железа: ")
        val vol = readLine()!!.toDouble()
        if (vol >= 0) {
            val mass = plotnost * vol
            val moles = mass / molarMass
            val atoms = moles * nA
            println("Масса железа: ${"%.3f".format(mass)} г")
            println("Количество вещества: ${"%.3f".format(moles)} моль")
            println("Количество атомов: ${"%.2e".format(atoms)}")
        }else {
            println("Ошибка: объем должен быть положительным числом")
        }

    }catch (e:NumberFormatException){
        println("Неверный формат данных");
    }
}
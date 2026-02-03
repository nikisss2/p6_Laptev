fun main (){
    try {
        var x: Double
        var result: Double
        var result1: Double
        println("Введите  x: ")
        x = readln()!!.toDouble()

        when{
            (x >= -3.5) -> {
                result = 1.2 * Math.pow(x, 2.0) + 3 * x - 9
                println("Результат функции: $result")
            }
            else -> println("X не в диапазоне 1-ой функции")
        }
        when {
            (x <= 3) -> {
                result1 = 12.1 / (2 * Math.pow(x, 2.0) + 1)
                println("Результат функции: $result1")
            }
            else -> println("X не в диапазоне 2-ой фукнции")
        }



    }
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
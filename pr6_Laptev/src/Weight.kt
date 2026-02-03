fun main (){
    try {
        var weight1: Int
        var weight2: Int
        var max: Int

        println("Введите  вес первого пакета: ")
        weight1 = readln()!!.toInt()
        println("Введите  вес второго пакета: ")
        weight2 = readln()!!.toInt()

        if (weight1 > weight2)
        {
            max = weight1
        } else
        {
            max = weight2
        }

        when (max){
            weight1 -> println("Первый пакет тяжелее")
            weight2 -> println("Второй пакет тяжелее")
        }
    }
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
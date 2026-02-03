fun main (){
    try {
        var tmp1: Int
        var tmp2: Int
        var tmp3: Int

        println("Введите температуру в Норвегии: ")
        tmp1 = readln()!!.toInt()
        println("Введите температуру в Швеции: ")
        tmp2 = readln()!!.toInt()
        println("Введите температуру в Финляндии: ")
        tmp3 = readln()!!.toInt()

        if (tmp1 < 65 && tmp2 < 65 && tmp3 < 65 && tmp1 > -55 && tmp2 > -55 && tmp3 > -55 ){

            when {
                (tmp1 < -13) -> println("Температура в Норвегии ниже, чем в Челябинске")
            }
            when{
                (tmp2 < -13) -> println("Температура в Швеции ниже, чем в Челябинске")
            }
            when {
                (tmp3 < -13) -> println("Температура в Финляндии ниже, чем в Челябинске")
            }
        } else {
            println("Невозможные температуры")
        }

    }
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
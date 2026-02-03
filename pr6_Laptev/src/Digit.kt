fun main (){
    try {
        var num1: Int
        var num2: Int
/*        var digit1: Int
        var digit2: Int*/

        println("Введите  первое число: ")
        num1 = readln()!!.toInt()
        println("Введите  второе число: ")
        num2 = readln()!!.toInt()
//
//        digit1 = (num1 / 10) * 10
//        digit2 = (num2 / 10 ) * 10

        when (num1){
            in 0..9 -> println("Первое число однозначное")
            in 10..99 -> println("Первое число двузначное ")
        }
        when (num2){
            in 0..9 -> println("Второе число однозначное")
            in 10..99 -> println("Второе число двузначное ")
        }

    }
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
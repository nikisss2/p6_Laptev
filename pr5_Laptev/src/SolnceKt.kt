fun main (){
    try {
    var num1: Double
    var num2: Double
    println("Введите первое число: ")
    num1 = readln()!!.toDouble()
    println("Введите второе число: ")
    num2 = readln()!!.toDouble()

    if (num1 > num2) {
        num1++
    } else if (num2 > num1) {
        num2++
    } else {
        num1 = Math.pow(num1, 3.0)
    }

    println("Числа: $num1, $num2")}
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
fun main (){
    try {
        var age: Int
        println("Введите  возраст (0-120): ")
        age = readln()!!.toInt()

        if (age >= 0 && age <= 120) {
            when (age) {
                in 0..2 -> println("Младенец")
                in 2..12 -> println("Ребенок")
                in 12..14 -> println("Подросток")
                in 14..18 -> println("Молодой")
                in 18..40 -> println("Взрослый")
                in 40..60 -> println("Преклонный")
                in 60..120 -> println("Старый")
            }
        } else {
            println("Возраст не в диапазоне")
        }
    }
    catch (e:NumberFormatException){
        println("Вы ввели не число")
    }
}
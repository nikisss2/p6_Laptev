fun main (){
    try {
        var num: Int
        var digit: Int
        println("Ââåäèòå òğåõçíà÷íîå ÷èñëî: ")
        num = readln()!!.toInt()

        if(num >= 100 && num <= 999){
            digit = num % 100 % 10

            if (digit % 2 == 0){
                println("Ïîñëåäíÿÿ öèôğà ÷åòíàÿ")
            } else {
                println("Ïîñëåäíÿÿ öèôğû íå÷åòíàÿ")
            }

        } else {
            println("Íåâåğíûé äèàïàçîí")
        }
    }
    catch (e:NumberFormatException){
        println("Âû ââåëè íå ÷èñëî")
    }
}
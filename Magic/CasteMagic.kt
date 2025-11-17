package Laba8

fun main() {
    val fireBall = Spell(name = "Огненный шар", width = 5, height = 3, symbol = "☄")
    println("Заклинение: ${fireBall.name}\nСимвол: ${fireBall.symbol}\nДлится: ${fireBall.duration}\n")

    val momentheal = InstantSpell(name = "Моментальное Лечение", symbol = "❤️‍🩹", power = 10)
    println("Заклинение: ${momentheal.name}\nСимвол: ${momentheal.symbol}\nСила: ${momentheal.power}\nДлится: ${momentheal.duration}\n")

    val iceSheet = Spell(name = "Ледяной щит", size = 4, symbol = "I")
    iceSheet.cast()
    println("Площадь ледяного щита: ${iceSheet.area()}")
}
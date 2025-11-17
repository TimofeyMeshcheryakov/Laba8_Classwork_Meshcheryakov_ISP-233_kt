package Laba8

fun main(){
    val pets = listOf(
        Wolf("Фенрир"),
        Cat("Мурзик"),
        Eagle("Скайвинд"),
        Bear("Балу")
    )
    for (i in pets){
        i.describe()
        i.makesound()
        println()
    }
}
package Laba8

fun main(){
    val artifact = listOf<MagicItem> (
        Weapon("Меч", 15, "Common", "Молния", true),
        Potion("Зелье невидимости", 50, "Legendary", 20, true),
        Relic("Ожирелье Furry", 100, "MYTHIC", "Не придумал", 99)
    )
    for (i in artifact){
        i.describe()
        println(i.use())
        println()
    }
}
package Laba8
fun main(){
    val horse = Horse("Плотва", 500, 2)
    horse.describe()
    horse.move()
    horse.specialAbility()
    println()
    val dragon = Dragon("Дракон", 1000, 1)
    dragon.describe()
    dragon.move()
    dragon.specialAbility()
    println()
    val telega = Magic_Telega("Павозка", 200, 5)
    telega.describe()
    telega.move()
    telega.specialAbility()
}

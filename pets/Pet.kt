package Laba8

open class Pet(
    val name: String = "",
    val maxHealth: Int = 0,
    val speed: Int = 0){
    open fun describe() {
        println("$name \n$maxHealth \n$speed")
    }
    open fun makesound(){
        println("$name подал голос")
    }
}
package Laba8

class Cat(name: String): Pet(name = name, speed = 80, maxHealth = 150) {
    val stealthLevel = 9
    override fun makesound(){
        println("$name МЯУУУУ БИТЧ")
    }
    override fun describe() {
        println("Имя - $name \nHP - $maxHealth \nSpeed - $speed\nНа самом деле его зовут ИГОООРЬ")
    }
}
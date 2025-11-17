package Laba8

class Bear(name: String): Pet(name = name, speed = 50, maxHealth = 550) {
    val strength = 10
    override fun makesound(){
        println("$name рычит")
    }
    override fun describe() {
        println("Имя - $name \nHP - $maxHealth \nSpeed - $speed\nСила, как у осла. ")
    }
}
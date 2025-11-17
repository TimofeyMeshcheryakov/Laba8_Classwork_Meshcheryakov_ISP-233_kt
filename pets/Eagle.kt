package Laba8

class Eagle(name: String): Pet(name = name, speed = 250, maxHealth = 50) {
    val flightHeight = 3
    override fun makesound(){
        println("$name кричит")
    }
    override fun describe() {
        println("Имя - $name \nHP - $maxHealth \nSpeed - $speed\nОрлик")
    }
}
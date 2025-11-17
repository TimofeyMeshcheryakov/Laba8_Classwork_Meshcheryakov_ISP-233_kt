package Laba8

class Wolf(name: String): Pet(name = name, speed = 10, maxHealth = 250) {
    val packSize = 3
    override fun makesound(){
        println("$name АУУУУУУФ")
    }
    override fun describe() {
        println("Имя - $name \nHP - $maxHealth \nSpeed - $speed\nТолько Волк в очках")
    }
}
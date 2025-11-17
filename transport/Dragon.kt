package Laba8

class Dragon(name: String, speed: Int, capacity: Int): Transport(name, speed, capacity) {
    override fun move() {
        println("Дракон летит по земле!")
    }
    override fun specialAbility(){
        println("Дышит огнём")
    }
}
package Laba8

class Horse(name: String, speed: Int, capacity: Int): Transport(name, speed, capacity) {
    override fun move() {
        println("Плотва бежит по земле!")
    }
    override fun specialAbility(){
        println("Может ускориться в бою.")
    }
}
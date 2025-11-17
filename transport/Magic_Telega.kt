package Laba8

class Magic_Telega(name: String, speed: Int, capacity: Int): Transport(name, speed, capacity) {
    override fun move() {
        println("Телега едет")
    }
    override fun specialAbility(){
        println("Перевозит тяжёлые грузы.")
    }
}
package Laba8

open class Transport(val name: String, val speed: Int, val capacity: Int) {
    fun describe(){
        println("Транспорт - $name\nСкорость - $speed\nМест - $capacity")
    }
    open fun move(){
        println("Двигается по земле")
    }
    open fun specialAbility(){

    }
}
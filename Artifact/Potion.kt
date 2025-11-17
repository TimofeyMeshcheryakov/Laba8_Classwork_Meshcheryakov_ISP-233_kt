package Laba8

class Potion(name:String, power: Int, rarity: String, val effectDuration: Int, val isConsumable: Boolean): MagicItem(name, power,rarity) {
    override fun describe(){
        println("Название - $name\nДлительность - $effectDuration\nСила - $power\nРедкость - $rarity\n1 Разовое - $isConsumable")
    }
    override fun use(): String {
        return if (isConsumable) "1-разовое" else "Не одноразовое"
    }
}
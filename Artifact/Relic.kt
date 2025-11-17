package Laba8

class Relic(name:String, power: Int, rarity: String, val origin: String, val charges: Int): MagicItem(name, power, rarity) {
    override fun describe(){
        println("Название - $name\nПроисхождение - $origin\nСила - $power\nРедкость - $rarity\nЗарядов - $charges")
    }
    override fun use(): String {
        return "Зарядов после исп - ${charges - 1}"
    }
}
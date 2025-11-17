package Laba8

class Weapon(name:String, power: Int, rarity: String, val damageType: String, val isTwoHanded: Boolean): MagicItem(name, power,rarity) {
    override fun describe(){
        println("Название - $name\nТип Урона - $damageType\nСила - $power\nРедкость - $rarity\nНужно две руки - $isTwoHanded")
    }
    override fun use(): String {
       return "Наносит [$damageType] урон силой [$power]"
    }
}
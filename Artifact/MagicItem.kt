package Laba8

open class MagicItem(val name: String, val power: Int, val rarity: String) {
    open fun describe(){
        println("Название - $name\nСила - $power\nРедкость - $rarity")
    }
    open fun use() : String {
        return "Нет эффекта"
    }
}
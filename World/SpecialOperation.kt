package Laba8

class SpecialOperation(
    title: String,
    reward: Int,
    val requiredClearance: Int,
    val isCovert: Boolean
): Mission(title, reward) {
    fun showReward(){
        println("\nИнформация о spec.ops:")
        println("Операция: $title \nAccess needed - $requiredClearance\nРежим Секретности: ${if (isCovert) "Совершенно секретно" else "Обычный"}")
    }
    override fun describe() {
        println("Спецоперация '$title'. Уровень допуска: $requiredClearance, режим: ${if (isCovert) "Секретно" else "Открыто"}, награда: $reward")
    }
}
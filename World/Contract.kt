package Laba8


class Contract(
    title: String,
    reward: Int,
    val clientName: String,
    val taskDescription: String,
    val isUrgent: Boolean = false
): Mission(title, reward) {

    fun printContractInfo() {
        println("\nИнформация о контракте:")
        println("Заказчик: $clientName")
        println("Задача: $taskDescription")
        println("Награда: $reward монет")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
    }

    override fun describe() {
        println("Контракт от $clientName: $taskDescription (${if (isUrgent) "СРОЧНО" else "Обычный"}), награда: $reward")
    }
}
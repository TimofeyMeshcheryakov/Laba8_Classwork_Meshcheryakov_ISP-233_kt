package Laba8

class Quest(
    title: String,
    reward: Int,
    val duration: Int,
    val difficulty: String,
    val questType: QuestType
): Mission(title, reward) {
    fun printInfo() {
        println("\nИнформация о квесте:")
        println("Тип квеста: ${questType.description}")
        println("Название квеста: ${title}, Время выполнения: ${duration}Ч, Награда: ${reward} золотых, Уровень сложности: ${difficulty}")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int {
        require(duration >= 0) {"Длительность не может быть отрецательной!"}
        return if (duration== 0) 0 else reward / duration
    }

    override fun describe() {
        println("Квест - '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }
}
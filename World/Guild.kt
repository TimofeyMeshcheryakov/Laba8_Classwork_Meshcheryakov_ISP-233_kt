package Laba8

fun main() {
    val work = listOf<Quest>(
        Quest(title = "Проверь дом", duration = 4, reward = 120, difficulty = "Средний", questType = QuestType.EXPLORE),
        Quest(title = "Убей осла", duration = 4, reward = 120, difficulty = "Сложныц", questType = QuestType.ELIMINATION),
        Quest(title = "Сопроводи торговца", duration = 4, reward = 120, difficulty = "Средний", questType = QuestType.ESCORT),
        Quest(title = "Проверь пещеру", duration = 4, reward = 120, difficulty = "Средний", questType = QuestType.EXPLORE),
        Quest(title = "Доставь осла", duration = 4, reward = 120, difficulty = "Средний", questType = QuestType.DELIVERY)
    )
    fun expl(){
        for (i in work) {
            if (i.questType == QuestType.EXPLORE){
                i.printInfo()
                i.describe()
                println()
            }
        }
    }
    expl()
}
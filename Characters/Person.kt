package Laba8
import Laba8.World.Quest
import Laba8.World.QuestType

fun main() {
    //// Тестируем NPC
    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
    println(blacksmith.giveQuest())
    blacksmith.trade()

    //// Тестируем Boss
    val dragon = Boss(name = "Алдуин", hp = 500, element = "Огонь", phaseCount = 4,
    isFinalBoss = true)
    dragon.startPhase(phaseNumber = 2)
    println(dragon.dropLoot())
    dragon.takeDamage(amount = 150)
    println()
    val trader = Trader("Ральф")
    trader.addQuest(Quest("Собрать травы", 2, 50, "Лёгкий", QuestType.DELIVERY))
    trader.addQuest(Quest("Убить furry", 999, 3, "Средний", QuestType.ELIMINATION))
    trader.showAvailableQuests()
    val seleqquest = trader.giveQuest(1)
    seleqquest.describe()
}
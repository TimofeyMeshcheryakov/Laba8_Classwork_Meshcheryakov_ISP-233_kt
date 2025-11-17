package Laba8

open class Enemy(
    name: String,
    hp: Int,
    element: String,
    val aggressionLevel: Int = 2
): GameCharacter(name, hp, element) {
    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")

        println("Осталось HP врага: $hp")
    }

    fun isStrong(): Boolean {
        return hp > 100
    }

    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное здоровье"
        }

        return when {
            hp <= 50 -> "Низкий"
            hp <= 150 -> "Средний"
            else -> "Высокий"
        }
    }
    fun calculatePower(): Int {
        return hp * aggressionLevel
    }
    fun printEnemyInfo() {
        println("Враг: $name\nЗдоровье: $hp\nСтихия: $element\nУровень агрессии: $aggressionLevel\nСила врага: ${calculatePower()}\nУровень угрозы: ${getThreatLevel()}")
        println("Сильный враг: ${if (isStrong()) "Да" else "Нет"}")
    }
}
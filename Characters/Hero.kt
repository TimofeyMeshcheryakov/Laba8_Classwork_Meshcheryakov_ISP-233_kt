package Laba8
import Laba8.Magic.Spell
import Laba8.World.Quest

class Hero(
    name: String = "Не указан",
    var level: Int = 0,
    hp: Int = 0,
    var gender: String = "Не указан",
    var role: String = "Бродяга",
    var mp: Int = 50,
    element: String = "Не указан"
): GameCharacter(name, hp, element) {


    fun sayHello() {
        println("Я – $name, мой путь только начинается!")
    }

    fun showStats() {
        println("""
            Имя: $name | Класс: $role | HP: $hp | MP: $mp |
            Level: $level | Element: $element
        """.trimIndent())
    }
    fun isAlive(): Boolean {
        return hp > 0
    }

    fun meditate() {
        println("$name медитирует...")
        mp += 20
        println("Мана восстановлена! Текущая мана: $mp")
    }

    fun takeDamage(amount: Int = 10) {
        println("$name получает $amount урона!")
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось здоровья: $hp")

        if (hp == 0) {
            die()
        }
    }

    fun die() {
        println("Герой $name умер!")
    }

    fun castSpell() {
        if (mp >= 10) {
            println("$name применяет магию!")
            mp -= 10
            if (mp < 0) mp = 0
            println("Осталось маны: $mp")
        } else {
            println("Недостаточно маны! У вас только $mp")
        }
    }

    fun heal() {
        if (mp >= 10) {
            println("Лечусь! Восстановлено здоровье, потрачено 10 маны.")
            hp += 10
            mp -= 10
            println("Здоровье: $hp | Мана: $mp")
        } else {
            println("Недостаточно маны! У вас только $mp")
        }
    }

    fun greet(name: String) {
        println("Привет, $name!")
    }
    fun canAcceptQuest(quest: Quest): Boolean {
        val canAccept = when (quest.difficulty.lowercase()) {
            "лёгкий" -> level >= 1
            "средний" -> level >= 3
            "сложный" -> level >= 5
            else -> false
        }

        if (canAccept) {
            println("$name может принять квест «${quest.title}»!")
        } else {
            println("$name не может принять квест «${quest.title}». Требуется более высокий уровень.")
        }

        return canAccept
    }

    fun canCast(spell: Spell): Boolean {return (spell.name.length <= level * 2) && (spell.width <= 5) && spell.height <= 5}
}
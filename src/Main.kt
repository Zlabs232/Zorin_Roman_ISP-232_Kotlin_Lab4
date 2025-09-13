fun main() {
    //Task 1
    showGameLogo()

    //Task 2
    showEnemy(n = "Гоблин", l = 23)
    showEnemy(n = "Орк", l = 7)

    //Task 3
    spawnEnemy("Волк")
    spawnEnemy("Дракон", 2, true)

    //Task 4
    spawnEnemy("Тролль", 300)
    spawnEnemy("Мопсярочник", 500, true)
}
fun showGameLogo() = println("=== EPIC QUEST ===")

fun showEnemy(n: String, l: Int) = println("Враг: $n (Уровень: $l)")

fun spawnEnemy(n: String, h: Int = 100, b: Boolean = false) =
    println("Враг: $n (Здоровье: $h HP${if (b) " | БОСС!" else ""}")
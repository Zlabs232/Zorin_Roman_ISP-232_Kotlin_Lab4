fun main() {
    //Task 1
    showGameLogo()

    //Task 2
    showEnemy(n = "Гоблин", l = 23)
    showEnemy(n = "Орк", l = 7)
}
fun showGameLogo() = println("=== EPIC QUEST ===")

fun showEnemy(n: String, l: Int) = println("Враг: $n (Уровень: $l)")
import kotlin.random.Random

fun main() {
    val secretNumber = Random.nextInt(1, 101)  // Генерируем число от 1 до 100
    var guess: Int? = null

    println("Угадайте число от 1 до 100")

    while (guess != secretNumber) {
        print("Введите число: ")
        guess = readLine()?.toIntOrNull()

        if (guess == null) {
            println("Введи корректное число")
            continue
        }

        when {
            guess < secretNumber -> println("Загаданное число больше")
            guess > secretNumber -> println("Загаданное число меньше")
            else -> println("Поздравляю. ты угадал число")
        }
    }
}
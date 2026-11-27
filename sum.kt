fun main() {
    println("Sum: ${sum(2, 3)}")
    println("Multiplication: ${multiplication(2, 2)}")
    println("Division: ${division(10, 0)}")
    println("Soustraction: ${soustraction(5, 2)}")
    println("Calculator: ${calculator(x = 2, y = 0, operation = "*")}")
}

fun sum(x: Int, y: Int): Int = x + y

fun multiplication(x: Int, y: Int): Int = x * y

fun soustraction(x: Int, y: Int): Int = x - y

fun division(x: Int, y: Int): Int? =
    try {
        x / y
    } catch (e: ArithmeticException) {
        println("Division impossible par zero")
        null
    }

fun calculator(x: Int, y: Int, operation: String): Int? =
    when (operation) {
        "+", "additionner" -> sum(x, y)
        "-", "soustraire" -> soustraction(x, y)
        "*", "multiplier" -> multiplication(x, y)
        "/", "diviser" -> division(x, y)
        else -> {
            println("Invalid operation: $operation")
            null
        }
    }
enum class Priority {
    LOW, MEDIUM, HIGH
}

data class Task(
    val title: String,
    val description: String,
    val priority: Priority,
    var isCompleted: Boolean = false
)
fun main() {
    val task1 = Task("Проект А", "Разработка нового функционала", Priority.HIGH)
    val task2 = Task("Проект А", "Разработка нового функционала", Priority.HIGH)
    val task3 = Task("Проект А", "Разработка нового функционала", Priority.MEDIUM)

    println("1. Демонстрация метода equals():")
    println("task1 == task2: ${task1 == task2}")
    println("task1 == task3: ${task1 == task3}")
    println()

    println("2. Демонстрация метода hashCode():")
    println("hashCode task1: ${task1.hashCode()}")
    println("hashCode task2: ${task2.hashCode()}")
    println("hashCode task3: ${task3.hashCode()}")
    println()

    println("3. Демонстрация метода toString():")
    println("task1: $task1")
    println("task2: $task2")
    println("task3: $task3")
    println()

    println("4. Демонстрация метода copy() с изменением приоритета:")
    val task1Copy = task1.copy(priority = Priority.LOW)
    println("Оригинал task1: $task1")
    println("Копия task1 с LOW приоритетом: $task1Copy")
    println("task1 == task1Copy: ${task1 == task1Copy}")
    val task1Completed = task1.copy(isCompleted = true)
    println("Копия task1 с isCompleted=true: $task1Completed")}



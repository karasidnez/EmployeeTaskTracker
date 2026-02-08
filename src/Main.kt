fun main() {
    println("=== Моделирование рабочего процесса ===\n")
    val employee = Employee("Иванов Иван Иванович", "Разработчик", 80000, 5)

    val devDepartment = DevelopmentDepartment()

    val task1 = Task(
        "Рефакторинг кода",
        "Провести рефакторинг модуля аутентификации",
        Priority.HIGH
    )

    val task2 = Task(
        "Добавить фичу",
        "Реализовать новый функционал экспорта отчетов",
        Priority.MEDIUM
    )

    val task3 = Task(
        "Исправить баг",
        "Исправить проблему с кэшированием данных",
        Priority.HIGH
    )

    println("1. Назначаем первую задачу:")
    employee.assignTask(task1)

    println("\n2. Пытаемся назначить вторую задачу:")
    employee.assignTask(task2)

    println("\n3. Завершаем текущую задачу:")
    task1.isCompleted = true
    println("Задача '${task1.title}' выполнена")

    println("\n4. Назначаем вторую задачу после завершения первой:")
    employee.assignTask(task2)

    println("\n" + "=".repeat(50))
    println("СВОДНЫЙ ОТЧЕТ:")
    println("=".repeat(50))


    println(employee.generateReport())

    println("\n" + devDepartment.generateReport())

    println("\n" + "=".repeat(50))
    println("ВСЕ ЗАДАЧИ:")
    println("=".repeat(50))
    val tasks = listOf(task1, task2, task3)
    tasks.forEachIndexed { index, task ->
        println("${index + 1}. ${task.title} | Приоритет: ${task.priority} | Статус: ${if (task.isCompleted) "✅ Выполнена" else "⏳ В процессе"}")
    }

    println("\n" + "=".repeat(50))
    println("ПОЛИМОРФИЗМ РЕПОРТОВ:")
    println("=".repeat(50))
    val reportGenerators: List<ReportGenerator> = listOf(employee, devDepartment)
    reportGenerators.forEach {
        println(it.generateReport())
        println("-".repeat(30))
    }
}
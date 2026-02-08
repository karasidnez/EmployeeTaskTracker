class Employee(
    private var fullName: String,
    private var position: String,
    private var salary: Int,
    private var yearsOfExperience: Int
) : ReportGenerator {
    // Добавляем свойство currentTask
    var currentTask: Task? = null
        private set

    fun getFullName(): String = fullName
    fun getPosition(): String = position
    fun getSalary(): Int = salary
    fun getYearsOfExperience(): Int = yearsOfExperience

    fun setSalary(value: Int) {
        if (value < 0) {
            println("Предупреждение: зарплата не может быть отрицательной. Установлено значение 0.")
            salary = 0
        } else {
            salary = value
        }
    }

    fun setYearsOfExperience(value: Int) {
        if (value > 50) {
            println("Предупреждение: опыт работы не может превышать 50 лет. Установлено значение 50.")
            yearsOfExperience = 50
        } else {
            yearsOfExperience = value
        }
    }

    // Метод для назначения задачи
    fun assignTask(newTask: Task) {
        if (currentTask != null && currentTask?.isCompleted == false) {
            println("Сотрудник уже занят задачей '${currentTask?.title}'")
        } else {
            currentTask = newTask
            println("Задача '${newTask.title}' назначена сотруднику $fullName")
        }
    }

    override fun generateReport(): String {
        val taskInfo = if (currentTask != null) {
            """
            |Текущая задача: ${currentTask?.title}
            |Приоритет: ${currentTask?.priority}
            |Статус: ${if (currentTask?.isCompleted == true) "Выполнена" else "В процессе"}
            |Описание: ${currentTask?.description}
            """.trimMargin()
        } else {
            "Текущая задача: Нет активной задачи"
        }

        return """
            |=================================
            |Отчет о сотруднике:
            |---------------------------------
            |ФИО: $fullName
            |Должность: $position
            |Зарплата: $salary руб.
            |Опыт работы: $yearsOfExperience лет
            |$taskInfo
            |=================================
        """.trimMargin()
    }
}
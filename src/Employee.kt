class Employee(
    private var fullName: String,
    private var position: String,
    private var salary: Int,
    private var yearsOfExperience: Int
) : ReportGenerator {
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

    override fun generateReport(): String {
        return """
            |=================================
            |Отчет о сотруднике:
            |---------------------------------
            |ФИО: $fullName
            |Должность: $position
            |Зарплата: $salary руб.
            |Опыт работы: $yearsOfExperience лет
            |=================================
        """.trimMargin()
    }
}
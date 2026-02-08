class Employee(
    private var fullName: String,
    private var position: String,
    private var salary: Int,
    private var yearsOfExperience: Int
) {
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
}

fun main() {
    val employee = Employee("Иванов Иван Иванович", "Менеджер", 50000, 3)
    employee.setSalary(-1000)
    employee.setSalary(60000)
    employee.setYearsOfExperience(60)
    employee.setYearsOfExperience(10)
    println("\nТекущие значения:")
    println("Зарплата: ${employee.getSalary()}")
    println("Опыт работы: ${employee.getYearsOfExperience()}")
}
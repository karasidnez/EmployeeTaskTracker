fun main() {
    val employee = Employee("Иванов Иван Иванович", "Менеджер", 50000, 3)
    val devDepartment = DevelopmentDepartment()
    val testDepartment = TestingDepartment()

    val reportGenerators: List<ReportGenerator> = listOf(employee, devDepartment, testDepartment)

    println("Демонстрация полиморфизма ReportGenerator:")
    println("=".repeat(50))

    for (generator in reportGenerators) {
        println(generator.generateReport())
        println()
    }

    println("Установка некорректной зарплаты:")
    employee.setSalary(-5000)
    println("Текущая зарплата: ${employee.getSalary()}")
}
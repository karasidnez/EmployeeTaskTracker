abstract class Department(open val departmentName: String) {
    abstract fun printDepartmentGoal()
}

class DevelopmentDepartment : Department("Разработка") {
    override fun printDepartmentGoal() {
        println("Писать чистый код")
    }
}

class TestingDepartment : Department("Тестирование") {
    override fun printDepartmentGoal() {
        println("Находить все баги")
    }
}

fun main() {
    val devDepartment = DevelopmentDepartment()
    val testDepartment = TestingDepartment()

    println("Отдел: ${devDepartment.departmentName}")
    devDepartment.printDepartmentGoal()

    println("\nОтдел: ${testDepartment.departmentName}")
    testDepartment.printDepartmentGoal()
}
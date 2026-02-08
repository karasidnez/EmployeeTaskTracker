abstract class Department(open val departmentName: String) {
    abstract fun printDepartmentGoal()
}

class DevelopmentDepartment : Department("Разработка"), ReportGenerator {
    override fun printDepartmentGoal() {
        println("Писать чистый код")
    }

    override fun generateReport(): String {
        return """
            |=================================
            |Отчет об отделе:
            |---------------------------------
            |Название отдела: $departmentName
            |Цель отдела: Писать чистый код
            |=================================
        """.trimMargin()
    }
}

class TestingDepartment : Department("Тестирование"), ReportGenerator {
    override fun printDepartmentGoal() {
        println("Находить все баги")
    }

    override fun generateReport(): String {
        return """
            |=================================
            |Отчет об отделе:
            |---------------------------------
            |Название отдела: $departmentName
            |Цель отдела: Находить все баги
            |=================================
        """.trimMargin()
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
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

fun main() {
    val manager = EmployeeManager()
    while (true) {
        println("Enter an option:")
        println("1. Add Employee\n2. View Employees\n3. Delete Employee\n4. Check In\n5. Check Out\n6. View Attendance\n7. View Working Hours of all Employees\n8. Exit")
        when (readln().trim()) {
            "1" -> addEmployee(manager)
            "2" -> viewEmployees(manager)
            "3" -> deleteEmployee(manager)
            "4" -> checkIn(manager)
            "5" -> checkOut(manager)
            "6" -> viewAttendance(manager)
            "7" -> getFromAndToDate(manager)
            "8" -> break
            else -> println("Enter valid option !")
        }
    }
}

fun addEmployee(manager: EmployeeManager) {
    println("Enter First Name:")
    val firstName = readln()
    println("Enter Last Name:")
    val lastName = readln()
    println("Select Role:\n1. INTERN\n2. EMPLOYEE\n3. MANAGER")
    val role = when (readln().toIntOrNull()) {
        1 -> Role.INTERN
        2 -> Role.EMPLOYEE
        3 -> Role.MANAGER
        else -> {
            println("Invalid role selection.")
            return
        }
    }
    println("Select Department:\n1. HUMAN RESOURCE\n2. DESIGN\n3. IT")
    val department = when (readln().toIntOrNull()) {
        1 -> Department.HUMAN_RESOURCE
        2 -> Department.DESIGN
        3 -> Department.IT
        else -> {
            println("Invalid department selection.")
            return
        }
    }
    println("Reporting To:")
    val reportingTo = readln()

    if (manager.addEmployee(firstName, lastName, role, department, reportingTo)) {
        println("Employee successfully added.")
    }
    else {
        println("Failed to add employee. Invalid data.")
    }
}

fun viewEmployees(manager: EmployeeManager) {
    println("All Employees:")
    println(manager.getAllEmployees())
}

fun deleteEmployee(manager: EmployeeManager) {
    println("Enter Employee ID to Delete:")
    val id = readln()
    println(if (manager.deleteEmployee(id)) "Employee deleted successfully !!" else "Employee not found")
}

fun checkIn(manager: EmployeeManager) {
    println("Enter Employee ID:")
    val id = readln()
    if (!manager.employeeList.employeeExists(id)) {
        println("Invalid ID !!")
        return
    }
    println("Enter Check-in Time (yyyy-MM-dd HH:mm) (or) Press Enter to use current time:")
    val input = readln()
    val time = if (input.isBlank()) LocalDateTime.now() else parseDateTime(input)

    if (time != null) {
        if (manager.checkIn(id, time)) {
            println("Employee checked in.")
        } else {
            println("Check-in failed. Already checked in today.")
        }
    }
}

fun checkOut(manager: EmployeeManager) {
    println("Enter Employee ID:")
    val id = readln()
    if (!manager.employeeList.employeeExists(id)) {
        println("Invalid ID !!")
        return
    }
    println("Enter Check-out Time (yyyy-MM-dd HH:mm) or press Enter to use current time:")
    val input = readln()
    val time = if (input.isBlank()) LocalDateTime.now() else parseDateTime(input)

    if (time != null) {
        if (manager.checkOut(id, time)) {
            println("Employee successfully checked-out!!")
        } else {
            println("Check-out failed. Possible reasons: employee not found, no check-in record, or check-out time is before check-in time.")
        }
    }
}

fun parseDateTime(input: String?): LocalDateTime? {
    if (input.isNullOrBlank()) return null
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
    return try {
        val parsedDateTime = LocalDateTime.parse(input.trim(), formatter)
        if (parsedDateTime.isAfter(LocalDateTime.now())) {
            println("Date-time cannot be in the future.")
            null
        }
        else {
            parsedDateTime
        }
    }
    catch (_: DateTimeParseException) {
        println("Invalid date-time format. Use yyyy-MM-dd HH:mm")
        null
    }
}

fun viewAttendance(manager: EmployeeManager) {
    println("Attendance Records:")
    println(manager.getAllAttendance())
}

fun getFromAndToDate(manager: EmployeeManager) {
    println("Enter Start Date (yyyy-MM-dd):")
    val start = LocalDate.parse(readln())
    println("Enter End Date (yyyy-MM-dd):")
    val end = LocalDate.parse(readln())
    println(manager.showWorkingHoursBetweenDates(start, end))
}
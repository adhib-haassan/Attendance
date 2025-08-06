import java.time.LocalDate
import java.time.LocalDateTime

class EmployeeManager {
    val employeeList = EmployeeList()
    val attendanceList = AttendanceList()

    init {
        val alice = Employee("Alice", "Morgan", Role.MANAGER, Department.HUMAN_RESOURCE, "")
        alice.validateEmployee(employeeList)
        employeeList.add(alice)

        val brian = Employee("Brian", "Khan", Role.MANAGER, Department.DESIGN, "")
        brian.validateEmployee(employeeList)
        employeeList.add(brian)

        val cathy = Employee("Cathy", "Jones", Role.MANAGER, Department.IT, "")
        cathy.validateEmployee(employeeList)
        employeeList.add(cathy)
    }

    fun addEmployee(firstName: String, lastName: String, role: Role, department: Department, reportingTo: String): Boolean {
        val newEmployee = Employee(firstName, lastName, role, department, reportingTo)
        return if (newEmployee.validateEmployee(employeeList)) {
            employeeList.add(newEmployee)
            true
        }
        else {
            false
        }
    }

    fun getAllEmployees(): String = employeeList.toString()

    fun deleteEmployee(employeeId: String): Boolean {
        return employeeList.deleteEmployee(employeeId)
    }

    fun checkIn(employeeId: String, dateTime: LocalDateTime): Boolean {
//        if (!employeeList.employeeExists(employeeId)) return false
        val attendance = Attendance(employeeId, dateTime)
        return attendanceList.add(attendance)
    }

    fun checkOut(employeeId: String, dateTime: LocalDateTime): Boolean {
        return attendanceList.checkOut(employeeId, dateTime)
    }

    fun getAllAttendance(): String = attendanceList.toString()

    fun showWorkingHoursBetweenDates(start: LocalDate, end: LocalDate): String {
        return attendanceList.summaryOfWorkingHours(start, end)
    }
}
import java.time.LocalDate
import java.time.LocalDateTime
class AttendanceList : ArrayList<Attendance>() {
    override fun add(element: Attendance): Boolean {
        return if (hasAlreadyCheckedIn(element.employeeId, element.dateTimeOfCheckIn.toLocalDate())) {
            false
        }
        else {
            super.add(element)
        }
    }

    fun hasAlreadyCheckedIn(employeeId: String, date: LocalDate): Boolean {
        return this.any {
            it.employeeId == employeeId && it.dateTimeOfCheckIn.toLocalDate() == date
        }
    }

//    fun hasAlreadyCheckedOut(employeeId: String, date: LocalDate): Boolean {
//        return this.any {
//            it.employeeId == employeeId && it.dateTimeOfCheckOut != null && it.dateTimeOfCheckIn.toLocalDate() == date
//        }
//    }

    fun checkOut(employeeId: String, dateTime: LocalDateTime): Boolean {
        val record = this.find {
            it.employeeId == employeeId && it.dateTimeOfCheckIn.toLocalDate() == dateTime.toLocalDate() && it.dateTimeOfCheckOut == null
        }
        return record?.checkOut(dateTime) ?: false
    }

    fun summaryOfWorkingHours(start: LocalDate, end: LocalDate): String {
        val filteredRecords = this.filter {
            it.dateTimeOfCheckIn.toLocalDate() in start..end && it.workedHours != null
        }.toMutableList()

        if (filteredRecords.isEmpty()) {
            return "No attendance records found between $start and $end."
        }

        // Manual sorting by employeeId
        for (i in 0 until filteredRecords.size - 1) {
            for (j in i + 1 until filteredRecords.size) {
                if (filteredRecords[i].employeeId > filteredRecords[j].employeeId) {
                    val temp = filteredRecords[i]
                    filteredRecords[i] = filteredRecords[j]
                    filteredRecords[j] = temp
                }
            }
        }

        val summary = StringBuilder("Total Working Hours Between $start and $end:\n")
        var currentEmployeeId = ""
        var totalHours = 0.0

        for (record in filteredRecords) {
            if (record.employeeId != currentEmployeeId && currentEmployeeId.isNotBlank()) {
                summary.append("Employee ID: $currentEmployeeId - Total Hours: %.2f\n".format(totalHours))
                totalHours = 0.0
            }
            currentEmployeeId = record.employeeId
            totalHours += toDoubleHours(record.workedHours)
        }
        summary.append("Employee ID: $currentEmployeeId - Total Hours: %.2f".format(totalHours))

        return summary.toString()
    }

    private fun toDoubleHours(time: String?): Double {
        if (time == null) return 0.0
        val parts = time.split(":")
        val hours = parts[0].toIntOrNull() ?: return 0.0
        val minutes = parts[1].toIntOrNull() ?: return 0.0
        return hours + (minutes / 60.0)
    }

    override fun toString(): String {
        if (this.isEmpty()) return "No attendance records found."
        return this.joinToString(separator = "\n")
    }
}
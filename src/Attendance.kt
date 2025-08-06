//import java.time.Duration
//import java.time.LocalDateTime
//
//class Attendance(
//    val employeeId: String,
//    val dateTimeOfCheckIn: LocalDateTime
//) {
//    var dateTimeOfCheckOut: LocalDateTime? = null
//    var workedHours: String? = null
//
//    fun checkOut(dateTime: LocalDateTime): Boolean {
//        return if (dateTime.isAfter(this.dateTimeOfCheckIn)) {
//            dateTimeOfCheckOut = dateTime
//            calculateWorkedHours()
//            true
//        }
//        else {
//            false
//        }
//    }
//
//    private fun calculateWorkedHours() {
//        if (dateTimeOfCheckOut != null) {
//            val duration = Duration.between(dateTimeOfCheckIn, dateTimeOfCheckOut)
//            val hours = duration.toHours()
//            val minutes = duration.toMinutes() % 60
//            workedHours = String.format("%02d:%02d", hours, minutes)
//        } else {
//            workedHours = null
//        }
//    }
//
//    override fun toString(): String {
//        val checkOut = dateTimeOfCheckOut?.toString() ?: "N/A"
//        val hours = workedHours ?: "N/A"
//        return "${this.employeeId} | Check-in: ${this.dateTimeOfCheckIn} | Check-out: $checkOut | Hours Worked: $hours"
//    }
//}

import java.time.Duration
import java.time.LocalDateTime

class Attendance(
    val employeeId: String,
    val dateTimeOfCheckIn: LocalDateTime
) {
    var dateTimeOfCheckOut: LocalDateTime? = null
    var workedHours: String? = null

    fun checkOut(dateTime: LocalDateTime): Boolean {
        return if (dateTime.isAfter(this.dateTimeOfCheckIn)) {
            dateTimeOfCheckOut = dateTime
            val duration = Duration.between(dateTimeOfCheckIn, dateTimeOfCheckOut)
            val hours = duration.toHours()
            val minutes = duration.toMinutes() % 60
            workedHours = String.format("%02d:%02d", hours, minutes)
            true
        }
        else {
            false
        }
    }

    override fun toString(): String {
        val checkOut = dateTimeOfCheckOut?.toString() ?: "N/A"
        val hours = workedHours ?: "N/A"
        return "${this.employeeId} | Check-in: ${this.dateTimeOfCheckIn} | Check-out: $checkOut | Hours Worked: $hours"
    }
}
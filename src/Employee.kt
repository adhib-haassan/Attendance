class Employee(
    val firstName: String,
    val lastName: String,
    val role: Role,
    val department: Department,
    val reportingTo: String
) {
    companion object {
        var idCounter = 1
    }

    var employeeId = ""

    fun validateEmployee(employeeList: EmployeeList): Boolean {
        var isValid=true
        if (firstName.isBlank() || firstName.any { it.isDigit() }){
            isValid=false
        }
        if (lastName.isBlank() || lastName.any { it.isDigit() }){
            isValid=false
        }
        if (role != Role.MANAGER) {
            val manager = employeeList.find { it.employeeId == reportingTo && it.role == Role.MANAGER }
            if (manager == null || reportingTo == employeeId){
                isValid=false
            }
        }
        if(isValid){
            val initials = firstName.first().uppercaseChar().toString() + lastName.first().uppercaseChar().toString()
            this.employeeId= initials + "%04d".format(idCounter++)
        }
        return isValid
    }

    override fun toString(): String {
        val baseInfo = "ID:$employeeId | Name:$firstName $lastName | Role:$role | Department:$department"
        return if (role == Role.MANAGER) baseInfo else "$baseInfo | Reporting to:$reportingTo"
    }
}

data class Employee(
    val id: String = generateId(),
    var firstName: String,
    var lastName: String,
    var role: Role,
    var department: Department,
    val attendance: MutableList<AttendanceRecord> = mutableListOf()
) {
    companion object {
        private var counter = 0
        fun generateId(): String {
            counter += 1
            return "E" + counter.toString().padStart(3, '0')
        }
    }
}

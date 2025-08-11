
import java.time.LocalDate
import java.time.LocalTime

class EmployeeDAO {
    private val employees = mutableListOf<Employee>()

    fun getAll(): List<Employee> = employees

    fun add(employee: Employee): Employee {
        employees.add(employee)
        return employee
    }

    fun findById(id: String) = employees.find { it.id == id }

    fun checkIn(id: String, date: LocalDate, time: LocalTime): String? {
        val emp = findById(id) ?: return "Employee not found"

        if (date.isAfter(LocalDate.now())) return "Date cannot be in the future"

        val existing = emp.attendance.find { it.date == date }
        if (existing != null && existing.checkInTime != null) return "Already checked in for this date"

        if (existing == null) {
            emp.attendance.add(AttendanceRecord(date = date, checkInTime = time))
        } else {
            existing.checkInTime = time
        }
        return null
    }

    fun checkOut(id: String, date: LocalDate, time: LocalTime): String? {
        val emp = findById(id) ?: return "Employee not found"

        val record = emp.attendance.find { it.date == date }
            ?: return "No check-in found for this date"

        if (record.checkInTime == null) return "Cannot check out without check-in"
        if (date != record.date) return "Check-out date must match check-in date"
        if (time.isBefore(record.checkInTime)) return "Check-out time must be after check-in time"
        if (record.checkOutTime != null) return "Already checked out for this date"

        record.checkOutTime = time
        return null
    }
}

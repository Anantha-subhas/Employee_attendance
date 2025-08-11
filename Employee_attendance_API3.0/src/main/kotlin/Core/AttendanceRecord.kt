
import java.time.LocalDate
import java.time.LocalTime

data class AttendanceRecord(
    val date: LocalDate,
    var checkInTime: LocalTime? = null,
    var checkOutTime: LocalTime? = null
)

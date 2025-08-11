import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response
import java.time.LocalDate
import java.time.LocalTime

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class EmployeeResource(private val dao: EmployeeDAO) {

    @GET
    fun getAll(): List<Employee> = dao.getAll()

    @POST
    fun addEmployee(req: EmployeeRequest): Response {
        val emp = Employee(
            firstName = req.firstName,
            lastName = req.lastName,
            role = req.role,
            department = req.department
        )
        dao.add(emp)
        return Response.status(Response.Status.CREATED).entity(emp).build()
    }

    @POST
    @Path("/{id}/attendance/checkin")
    fun checkIn(@PathParam("id") id: String, req: AttendanceRequest): Response {
        val date = LocalDate.parse(req.date)
        val time = LocalTime.parse(req.time)
        val error = dao.checkIn(id, date, time)
        return if (error != null) {
            Response.status(Response.Status.BAD_REQUEST).entity(mapOf("error" to error)).build()
        } else {
            Response.status(Response.Status.OK).entity(mapOf("message" to "Checked in successfully")).build()
        }
    }

    @POST
    @Path("/{id}/attendance/checkout")
    fun checkOut(@PathParam("id") id: String, req: AttendanceRequest): Response {
        val date = LocalDate.parse(req.date)
        val time = LocalTime.parse(req.time)
        val error = dao.checkOut(id, date, time)
        return if (error != null) {
            Response.status(Response.Status.BAD_REQUEST).entity(mapOf("error" to error)).build()
        } else {
            Response.status(Response.Status.OK).entity(mapOf("message" to "Checked out successfully")).build()
        }
    }
}

data class EmployeeRequest(
    val firstName: String,
    val lastName: String,
    val role: Role,
    val department: Department
)

data class AttendanceRequest(
    val date: String, // yyyy-MM-dd
    val time: String  // HH:mm
)

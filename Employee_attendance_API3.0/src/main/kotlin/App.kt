import com.fasterxml.jackson.module.kotlin.KotlinModule
//import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.dropwizard.Application
import io.dropwizard.setup.Environment

class App : Application<AppConfig>() {
    override fun run(config: AppConfig, env: Environment) {
        val employeeDAO = EmployeeDAO()
        env.jersey().register(EmployeeResource(employeeDAO))
        // Configure Jackson's ObjectMapper to support Kotlin
        env.objectMapper.registerModule(KotlinModule())
    }
}

fun main(args: Array<String>) {
    App().run(*args)
}

// to run

// Invoke-RestMethod -Uri "http://localhost:8080/employees" -Method POST -ContentType "application/json" -Body '{"firstName":"John","lastName":"Doe","role":"DEVELOPER","department":"IT"}'
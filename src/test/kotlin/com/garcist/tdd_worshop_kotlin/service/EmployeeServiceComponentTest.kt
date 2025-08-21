package com.garcist.tdd_worshop_kotlin.service

import com.garcist.tdd_worshop_kotlin.model.Employee
import com.garcist.tdd_worshop_kotlin.repository.EmployeeRepository
import com.garcist.tdd_worshop_kotlin.errors.EmployeeAlreadyExistsException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.BeforeEach
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Primary
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@SpringBootTest
@SpringJUnitConfig(EmployeeServiceComponentTest.TestConfig::class)
class EmployeeServiceComponentTest {

    @TestConfiguration
    class TestConfig {
        @Bean
        @Primary
        fun mockEmployeeRepository(): EmployeeRepository {
            return InMemoryEmployeeRepository()
        }
    }
    
    class InMemoryEmployeeRepository : EmployeeRepository {
        private val employees = mutableListOf<Employee>()
        
        override fun save(employee: Employee): Employee {
            employees.add(employee)
            return employee
        }
        
        override fun findByPassport(passport: String): Employee? {
            return employees.find { it.passport.value == passport }
        }
        
        fun clear() {
            employees.clear()
        }
    }

    @Autowired
    private lateinit var employeeService: EmployeeService

    @Autowired
    private lateinit var employeeRepository: EmployeeRepository

    @BeforeEach
    fun setUp() {
        (employeeRepository as InMemoryEmployeeRepository).clear()
    }

    @Test
    fun `should integrate service and repository to save employee successfully`() {
        val name = "Carlos"
        val lastName = "García" 
        val passport = "ESP123456"

        val savedEmployee = employeeService.save(name, lastName, passport)

        assertNotNull(savedEmployee.id.value)
        assertEquals(name, savedEmployee.name.value)
        assertEquals(lastName, savedEmployee.lastName.value)
        assertEquals(passport, savedEmployee.passport.value)
        
        val foundEmployee = employeeRepository.findByPassport(passport)
        assertNotNull(foundEmployee)
        assertEquals(savedEmployee.id.value, foundEmployee!!.id.value)
    }
} 
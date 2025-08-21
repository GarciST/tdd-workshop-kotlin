package com.garcist.tdd_worshop_kotlin.service

import com.garcist.tdd_worshop_kotlin.model.Employee
import com.garcist.tdd_worshop_kotlin.model.EmployeeId
import com.garcist.tdd_worshop_kotlin.model.Name
import com.garcist.tdd_worshop_kotlin.model.LastName
import com.garcist.tdd_worshop_kotlin.model.Passport
import com.garcist.tdd_worshop_kotlin.repository.EmployeeRepository
import com.garcist.tdd_worshop_kotlin.errors.EmployeeAlreadyExistsException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.BeforeEach
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class EmployeeServiceTest {

    private val mockRepository = object : EmployeeRepository {
        private val employees = mutableListOf<Employee>()
        
        override fun save(employee: Employee): Employee = employee.also { employees.add(it) }
        
        override fun findByPassport(passport: String): Employee? = 
            employees.find { it.passport.value == passport }
        
        fun clear() = employees.clear()
    }

    private val employeeService = EmployeeService(mockRepository)

    @BeforeEach
    fun setUp() {
        mockRepository.clear()
    }

    @Test
    fun `should orchestrate employee creation and persistence successfully`() {
        val name = "Carlos"
        val lastName = "García"
        val passport = "ABC123"

        val savedEmployee = employeeService.save(name, lastName, passport)

        assertNotNull(savedEmployee.id.value)
        assertEquals(name, savedEmployee.name.value)
        assertEquals(lastName, savedEmployee.lastName.value)
        assertEquals(passport, savedEmployee.passport.value)
    }

    @Test
    fun `should call repository to check for existing employee before creation`() {
        val name = "Carlos"
        val lastName = "García"
        val passport = "ABC123"
        
        val existingEmployee = Employee.of("Ana", "Rodríguez", passport)
        mockRepository.save(existingEmployee)

        val exception = assertThrows<EmployeeAlreadyExistsException> {
            employeeService.save(name, lastName, passport)
        }
        
        assertEquals("Employee with passport $passport already exists", exception.message)
    }

    @Test
    fun `should delegate to repository for persistence`() {
        val name = "Carlos"
        val lastName = "García"
        val passport = "ABC123"

        val savedEmployee = employeeService.save(name, lastName, passport)
        val foundEmployee = mockRepository.findByPassport(passport)

        assertNotNull(foundEmployee)
        assertEquals(savedEmployee.id.value, foundEmployee!!.id.value)
        assertEquals(savedEmployee.name.value, foundEmployee.name.value)
        assertEquals(savedEmployee.lastName.value, foundEmployee.lastName.value)
        assertEquals(savedEmployee.passport.value, foundEmployee.passport.value)
    }

    @Test
    fun `should allow multiple employees with different passports`() {
        val employee1 = employeeService.save("Carlos", "García", "ABC123")
        val employee2 = employeeService.save("Ana", "Rodríguez", "DEF456")

        assertNotNull(employee1.id.value)
        assertNotNull(employee2.id.value)
        assertTrue(employee1.id.value != employee2.id.value)
    }
} 
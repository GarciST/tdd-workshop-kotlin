package com.garcist.tdd_worshop_kotlin.model

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class EmployeeTest {

    @Test
    fun `should create employee with valid data`() {
        val name = "Carlos"
        val lastName = "García"
        val passport = "ABC123"

        val employee = Employee.of(name, lastName, passport)

        assertNotNull(employee.id.value)
        assertEquals(name, employee.name.value)
        assertEquals(lastName, employee.lastName.value)
        assertEquals(passport, employee.passport.value)
    }
} 
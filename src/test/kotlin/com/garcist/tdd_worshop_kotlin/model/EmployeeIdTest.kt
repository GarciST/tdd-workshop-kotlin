package com.garcist.tdd_worshop_kotlin.model

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNotEquals

class EmployeeIdTest {

    @Test
    fun `should generate unique employee id`() {
        val id1 = EmployeeId.generate()
        val id2 = EmployeeId.generate()
        
        assertNotNull(id1.value)
        assertNotNull(id2.value)
        assertNotEquals(id1.value, id2.value)
    }

    @Test
    fun `should create employee id from string`() {
        val idValue = "test-id-123"
        
        val employeeId = EmployeeId.fromString(idValue)
        
        assertEquals(idValue, employeeId.value)
    }
} 
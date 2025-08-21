package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyLastNameException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class LastNameTest {

    @Test
    fun `should create lastName with valid value`() {
        val validLastName = "García"
        
        val lastName = LastName.of(validLastName)
        
        assertEquals(validLastName, lastName.value)
    }

    @Test
    fun `should throw exception when creating lastName with empty value`() {
        val exception = assertThrows<EmptyLastNameException> {
            LastName.of("")
        }
        
        assertEquals("Last name cannot be empty", exception.message)
    }
} 
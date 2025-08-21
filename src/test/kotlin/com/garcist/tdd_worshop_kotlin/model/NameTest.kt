package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyNameException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class NameTest {

    @Test
    fun `should create name with valid value`() {
        val validName = "Carlos"
        
        val name = Name.of(validName)
        
        assertEquals(validName, name.value)
    }

    @Test
    fun `should throw exception when creating name with empty value`() {
        val exception = assertThrows<EmptyNameException> {
            Name.of("")
        }
        
        assertEquals("Name cannot be empty", exception.message)
    }
} 
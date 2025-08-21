package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyPassportException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class PassportTest {

    @Test
    fun `should create passport with valid value`() {
        val validPassport = "ABC123"
        
        val passport = Passport.of(validPassport)
        
        assertEquals(validPassport, passport.value)
    }

    @Test
    fun `should throw exception when creating passport with empty value`() {
        val exception = assertThrows<EmptyPassportException> {
            Passport.of("")
        }
        
        assertEquals("Passport cannot be empty", exception.message)
    }
} 
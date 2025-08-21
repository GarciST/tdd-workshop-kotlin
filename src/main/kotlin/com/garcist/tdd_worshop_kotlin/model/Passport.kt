package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyPassportException

@JvmInline
value class Passport private constructor(val value: String) {
    
    companion object {
        fun of(value: String): Passport {
            if (value.isBlank()) {
                throw EmptyPassportException()
            }
            return Passport(value)
        }
    }
} 
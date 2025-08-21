package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyLastNameException

@JvmInline
value class LastName private constructor(val value: String) {
    
    companion object {
        fun of(value: String): LastName {
            if (value.isBlank()) {
                throw EmptyLastNameException()
            }
            return LastName(value)
        }
    }
} 
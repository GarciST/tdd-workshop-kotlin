package com.garcist.tdd_worshop_kotlin.model

import com.garcist.tdd_worshop_kotlin.errors.EmptyNameException

@JvmInline
value class Name private constructor(val value: String) {
    
    companion object {
        fun of(value: String): Name {
            if (value.isBlank()) {
                throw EmptyNameException()
            }
            return Name(value)
        }
    }
} 
package com.garcist.tdd_worshop_kotlin.model

import java.util.UUID

@JvmInline
value class EmployeeId private constructor(val value: String) {
    
    companion object {
        fun generate(): EmployeeId {
            return EmployeeId(UUID.randomUUID().toString())
        }
        
        fun fromString(value: String): EmployeeId {
            return EmployeeId(value)
        }
    }
} 
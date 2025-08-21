package com.garcist.tdd_worshop_kotlin.repository

import com.garcist.tdd_worshop_kotlin.model.Employee

interface EmployeeRepository {
    fun save(employee: Employee): Employee
    fun findByPassport(passport: String): Employee?
} 
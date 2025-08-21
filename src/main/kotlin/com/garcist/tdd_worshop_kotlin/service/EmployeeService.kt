package com.garcist.tdd_worshop_kotlin.service

import com.garcist.tdd_worshop_kotlin.model.Employee
import com.garcist.tdd_worshop_kotlin.repository.EmployeeRepository
import com.garcist.tdd_worshop_kotlin.errors.EmployeeAlreadyExistsException
import org.springframework.stereotype.Service

@Service
class EmployeeService(private val repository: EmployeeRepository) {
    
    fun save(name: String, lastName: String, passport: String): Employee {
        val existingEmployee = repository.findByPassport(passport)
        if (existingEmployee != null) {
            throw EmployeeAlreadyExistsException("Employee with passport $passport already exists")
        }
        
        val employee = Employee.of(name, lastName, passport)
        return repository.save(employee)
    }
} 
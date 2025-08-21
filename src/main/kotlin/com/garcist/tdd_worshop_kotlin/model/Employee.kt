package com.garcist.tdd_worshop_kotlin.model

data class Employee private constructor(
    val id: EmployeeId,
    val name: Name,
    val lastName: LastName,
    val passport: Passport
) {
    companion object {
        fun of(
            name: String, 
            lastName: String, 
            passport: String
        ): Employee {
            return Employee(
                id = EmployeeId.generate(),
                name = Name.of(name),
                lastName = LastName.of(lastName),
                passport = Passport.of(passport)
            )
        }

    }
} 
package com.example.parcial2.model

import java.time.LocalDate

data class Category(val id: Int, val name: String)

data class Trip(
    val id: Int,
    val name: String,
    val destination: String,
    val startDate: LocalDate,
    val endDate: LocalDate
)

data class Expense(
    val id: Int,
    val tripId: Int,
    val description: String,
    val amount: Double,
    val category: String,
    val date: LocalDate
)
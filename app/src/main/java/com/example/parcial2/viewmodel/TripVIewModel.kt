package com.example.parcial2.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.parcial2.model.Category
import com.example.parcial2.model.Expense
import com.example.parcial2.model.Trip
import java.time.LocalDate

class TripViewModel : ViewModel() {

    val categories = listOf(
        Category(1, "Transporte"),
        Category(2, "Alojamiento"),
        Category(3, "Alimentación"),
        Category(4, "Entretenimiento"),
        Category(5, "Compras"),
        Category(6, "Otros")
    )

    val trips = mutableStateListOf<Trip>()
    val expenses = mutableStateListOf<Expense>()

    private var nextTripId = 1
    private var nextExpenseId = 1

    fun getTrip(id: Int): Trip? = trips.find { it.id == id }

    fun expensesOf(tripId: Int): List<Expense> = expenses.filter { it.tripId == tripId }

    fun totalOf(tripId: Int): Double = expensesOf(tripId).sumOf { it.amount }

    private fun parseDate(text: String): LocalDate? =
        try { LocalDate.parse(text.trim()) } catch (e: Exception) { null }

    /** Devuelve null si todo salió bien, o el mensaje de error. */
    fun createTrip(name: String, destination: String, start: String, end: String): String? {
        if (name.isBlank() || destination.isBlank() || start.isBlank() || end.isBlank())
            return "Todos los campos son obligatorios"
        val startDate = parseDate(start)
        val endDate = parseDate(end)
        if (startDate == null || endDate == null)
            return "Formato de fecha inválido. Usa yyyy-MM-dd (ej: 2026-12-20)"
        if (endDate.isBefore(startDate))
            return "La fecha de finalización no puede ser anterior a la de inicio"

        trips.add(Trip(nextTripId++, name.trim(), destination.trim(), startDate, endDate))
        return null
    }

    /** Devuelve null si todo salió bien, o el mensaje de error. */
    fun addExpense(
        tripId: Int,
        description: String,
        amountText: String,
        category: String,
        dateText: String
    ): String? {
        val trip = getTrip(tripId) ?: return "Viaje no encontrado"
        if (description.isBlank() || amountText.isBlank() || category.isBlank() || dateText.isBlank())
            return "Todos los campos son obligatorios"
        val amount = amountText.replace(",", ".").toDoubleOrNull()
        if (amount == null || amount <= 0)
            return "El valor debe ser un número mayor a 0"
        val date = parseDate(dateText)
            ?: return "Formato de fecha inválido. Usa yyyy-MM-dd (ej: 2026-12-20)"
        if (date.isBefore(trip.startDate) || date.isAfter(trip.endDate))
            return "La fecha debe estar entre ${trip.startDate} y ${trip.endDate}"

        expenses.add(Expense(nextExpenseId++, tripId, description.trim(), amount, category, date))
        return null
    }
}
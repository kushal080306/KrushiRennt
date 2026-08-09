package com.example.data

data class User(
    val id: String = "",
    val name: String = "",
    val mobile: String = "",
    val email: String = "",
    val role: String = "", // "RENTER" or "OWNER"
    val language: String = "en",
    val location: String = ""
)

data class Equipment(
    val id: String = "",
    val ownerId: String = "",
    val name: String = "",
    val category: String = "",
    val brand: String = "",
    val model: String = "",
    val condition: String = "",
    val priceDay: Double = 0.0,
    val location: String = "",
    val imageUrl: String = "",
    val isAvailable: Boolean = true
)

data class Booking(
    val id: String = "",
    val renterId: String = "",
    val ownerId: String = "",
    val equipmentId: String = "",
    val startDate: Long = 0L,
    val durationDays: Int = 1,
    val totalPrice: Double = 0.0,
    val status: String = "PENDING" // PENDING, ACCEPTED, ACTIVE, RETURNED, COMPLETED, CANCELLED
)

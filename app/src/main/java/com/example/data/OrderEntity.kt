package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val phoneNumber: String,
    val deliveryCity: String,
    val specificAddress: String,
    val notes: String = "",
    val paymentMethod: String,
    val orderSummary: String,
    val totalAmount: Double,
    val orderStatus: String = "Pending",
    val timestamp: Long = System.currentTimeMillis()
)

package com.example.p10

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class OrderDetails(
    val productName: String,
    val quantity: Int
)
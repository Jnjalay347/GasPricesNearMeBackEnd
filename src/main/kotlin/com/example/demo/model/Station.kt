package com.example.demo.model

import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
data class Station(

    @Id
    val coordinates: String,

    val address: String,

    val stationName: String,

    val prices: String,

    val rating: Double
)
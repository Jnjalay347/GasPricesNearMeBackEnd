package com.example.demo.model

import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
data class Report(

    @Id
    val address: String,

    val prices: String,

    val rating: Int
)
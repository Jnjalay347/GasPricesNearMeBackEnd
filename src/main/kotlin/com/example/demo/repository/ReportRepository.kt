package com.example.demo.repository

import com.example.demo.model.Report
import org.springframework.data.jpa.repository.JpaRepository

interface ReportRepository : JpaRepository<Report, String>


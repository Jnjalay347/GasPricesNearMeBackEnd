package com.example.demo.controller

import com.example.demo.model.Report
import com.example.demo.repository.ReportRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/reports")
class ReportController(
    val reportRepository: ReportRepository
) {

    @GetMapping
    fun getReports(): List<Report> {
        return reportRepository.findAll()
    }

    @PostMapping
    fun submitReport(@RequestBody report: Report): Report {
        return reportRepository.save(report)
    }
}
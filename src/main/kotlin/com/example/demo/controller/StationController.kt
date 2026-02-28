package com.example.demo.controller

import com.example.demo.model.Station
import com.example.demo.repository.StationRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/stations")
class StationController(
    val stationRepository: StationRepository
) {

    @GetMapping
    fun getStations(): List<Station> {
        return stationRepository.findAll()
    }

    @PostMapping
    fun addStation(@RequestBody station: Station): Station {
        return stationRepository.save(station)
    }
}
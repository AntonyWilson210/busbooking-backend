package com.example.busbooking.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.busbooking.response_object.TravelRequest;
import com.example.busbooking.response_object.TravelRes;
import com.example.busbooking.services.TravelService;
@CrossOrigin
@RestController
@RequestMapping("/api/travel")
public class TravelController {

    @Autowired
    TravelService travelService;


    // =========================================================
    // HEALTH CHECK
    // =========================================================

    @GetMapping("/health")
    public String health() {

        return "Travel server running...";
    }


    // =========================================================
    // CREATE TRAVEL
    // =========================================================

    @PostMapping
    public ResponseEntity<String> createTravel(
            @RequestBody TravelRequest travel) {

        return travelService.CreateTravel(travel);
    }


    // =========================================================
    // GET ALL TRAVELS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<TravelRes>> getAllTravels() {

        return travelService.getAllTravelService();
    }


    // =========================================================
    // GET TRAVEL BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<?> getTravelById(
            @PathVariable int id) {

        return travelService.getTravelByIdService(id);
    }


    // =========================================================
    // UPDATE TRAVEL
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTravelById(
            @PathVariable int id,
            @RequestBody TravelRequest travel) {

        return travelService.updateTravelById(id, travel);
    }


    // =========================================================
    // DELETE TRAVEL
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTravelById(
            @PathVariable int id) {

        return travelService.deleteTravelById(id);
    }
}
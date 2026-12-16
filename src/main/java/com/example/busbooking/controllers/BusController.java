package com.example.busbooking.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.busbooking.response_object.BusRequest;
import com.example.busbooking.response_object.BusRes;
import com.example.busbooking.services.BusService;

@CrossOrigin
@RestController
@RequestMapping("/api/bus")
public class BusController {

    @Autowired
    BusService busService;

    @GetMapping("/health")
    public String health() {

        return "Bus Booking server running...";
    }

    @PostMapping
    public ResponseEntity<String> createBus(
            @RequestBody BusRequest bus) {

        System.out.println(bus);

        return busService.createBus(bus);
    }

    @GetMapping
    public ResponseEntity<List<BusRes>> getAllBuses() {

        return busService.getAllBusService();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBusById(
            @PathVariable int id) {

        return busService.getBusByIdService(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBusById(
            @PathVariable int id,
            @RequestBody BusRequest bus) {

        return busService.updateBusById(id, bus);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBusById(
            @PathVariable int id) {

        return busService.deleteBusById(id);
    }
}
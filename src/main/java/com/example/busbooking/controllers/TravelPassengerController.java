package com.example.busbooking.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.busbooking.response_object.TravelPassengerRequest;
import com.example.busbooking.response_object.TravelPassengerRes;
import com.example.busbooking.services.TravelPassengerService;

@CrossOrigin
@RestController
@RequestMapping("/api/passenger")
public class TravelPassengerController {

    @Autowired
    TravelPassengerService travelPassengerService;


    // =========================================================
    // HEALTH
    // =========================================================

    @GetMapping("/health")
    public String health() {

        return "Passenger server running...";
    }


    // =========================================================
    // CREATE / BOOK SEAT
    // =========================================================

    @PostMapping
    public ResponseEntity<?> createPassenger(
            @RequestBody TravelPassengerRequest passenger) {

        return travelPassengerService
                .createPassenger(passenger);
    }


    // =========================================================
    // GET ALL PASSENGERS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<TravelPassengerRes>>
            getAllPassengers() {

        return travelPassengerService
                .getAllPassengers();
    }


    // =========================================================
    // GET PASSENGER BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<?> getPassengerById(
            @PathVariable int id) {

        return travelPassengerService
                .getPassengerById(id);
    }


    // =========================================================
    // UPDATE PASSENGER
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePassenger(
            @PathVariable int id,
            @RequestBody TravelPassengerRequest passenger) {

        return travelPassengerService
                .updatePassenger(id, passenger);
    }


    // =========================================================
    // REJECT / CANCEL BOOKING
    // =========================================================

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectBooking(
            @PathVariable int id) {

        return travelPassengerService
                .rejectBooking(id);
    }


    // =========================================================
    // AVAILABLE SEATS
    // =========================================================

    @GetMapping("/travel/{travelId}/available-seats")
    public ResponseEntity<?> getAvailableSeats(
            @PathVariable int travelId) {

        return travelPassengerService
                .getAvailableSeats(travelId);
    }


    // =========================================================
    // TOTAL BOOKINGS
    // =========================================================

    @GetMapping("/travel/{travelId}/total-bookings")
    public ResponseEntity<?> getTotalBookings(
            @PathVariable int travelId) {

        return travelPassengerService
                .getTotalBookings(travelId);
    }


    // =========================================================
    // TRAVEL DETAILS + ALL BOOKED USERS
    // =========================================================

    @GetMapping("/travel/{travelId}/details")
    public ResponseEntity<?> getTravelDetails(
            @PathVariable int travelId) {

        return travelPassengerService
                .getTravelDetails(travelId);
    }
    
    // =========================================================
    // BOOK MULTIPLE SEATS
    // =========================================================
    @PostMapping("/book-multiple")
    public ResponseEntity<?> bookMultiple(
            @RequestBody com.example.busbooking.response_object.MultiBookingRequest request) {
        return travelPassengerService.bookMultipleSeats(request);
    }

    // =========================================================
    // SEAT MAP (GENDER & USER INFO)
    // =========================================================
    @GetMapping("/travel/{travelId}/seat-map")
    public ResponseEntity<?> getSeatMap(@PathVariable int travelId) {
        return travelPassengerService.getSeatMap(travelId);
    }
    
    

}
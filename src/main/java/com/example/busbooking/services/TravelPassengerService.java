package com.example.busbooking.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.busbooking.models.Buses;
import com.example.busbooking.models.Travel;
import com.example.busbooking.models.TravelPassenger;
import com.example.busbooking.models.Users;

import com.example.busbooking.repository.BusRepo;
import com.example.busbooking.repository.TravelPassengerRepo;
import com.example.busbooking.repository.TravelRepo;
import com.example.busbooking.repository.UserRepo;

import com.example.busbooking.response_object.BookedPassengerRes;
import com.example.busbooking.response_object.SeatAvailabilityRes;
import com.example.busbooking.response_object.TravelDetailsRes;
import com.example.busbooking.response_object.TravelPassengerRequest;
import com.example.busbooking.response_object.TravelPassengerRes;
import com.example.busbooking.response_object.UserRes;

@Service
public class TravelPassengerService {

    @Autowired
    TravelPassengerRepo travelPassengerRepo;

    @Autowired
    TravelRepo travelRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    BusRepo busRepo;


    // =========================================================
    // CREATE PASSENGER / BOOK SEAT
    // =========================================================

    public ResponseEntity<?> createPassenger(
            TravelPassengerRequest passenger) {

        try {

            // -------------------------------------------------
            // Validate Travel ID
            // -------------------------------------------------

            if (passenger.travel_id() <= 0) {

                return ResponseEntity
                        .status(400)
                        .body("Invalid Travel Id");
            }


            // -------------------------------------------------
            // Validate User ID
            // -------------------------------------------------

            if (passenger.user_id() <= 0) {

                return ResponseEntity
                        .status(400)
                        .body("Invalid User Id");
            }


            // -------------------------------------------------
            // Validate Seat Number
            // -------------------------------------------------

            if (passenger.seatno() <= 0) {

                return ResponseEntity
                        .status(400)
                        .body("Invalid Seat Number");
            }


            // -------------------------------------------------
            // Validate Passenger Name
            // -------------------------------------------------

            if (passenger.passengername() == null ||
                passenger.passengername().isBlank()) {

                return ResponseEntity
                        .status(400)
                        .body("Passenger name is required");
            }


            // -------------------------------------------------
            // Validate Age
            // -------------------------------------------------

            if (passenger.age() <= 0) {

                return ResponseEntity
                        .status(400)
                        .body("Invalid age");
            }


            // -------------------------------------------------
            // Validate Proof Type
            // -------------------------------------------------

            if (passenger.prooftype() == null) {

                return ResponseEntity
                        .status(400)
                        .body("Proof type is required");
            }


            // -------------------------------------------------
            // Validate Proof Number
            // -------------------------------------------------

            if (passenger.proofno() == null ||
                passenger.proofno().isBlank()) {

                return ResponseEntity
                        .status(400)
                        .body("Proof number is required");
            }


            // -------------------------------------------------
            // Validate Gender
            // -------------------------------------------------

            if (passenger.gender() == null) {

                return ResponseEntity
                        .status(400)
                        .body("Gender is required");
            }


            // =================================================
            // FIND TRAVEL
            // =================================================

            Optional<Travel> travelOptional =
                    travelRepo.findById(
                            passenger.travel_id()
                    );

            if (travelOptional.isEmpty()) {

                return ResponseEntity
                        .status(404)
                        .body("Travel not found");
            }

            Travel travel = travelOptional.get();


            // =================================================
            // FIND USER
            // =================================================

            Optional<Users> userOptional =
                    userRepo.findById(
                            passenger.user_id()
                    );

            if (userOptional.isEmpty()) {

                return ResponseEntity
                        .status(404)
                        .body("User not found");
            }

            Users user = userOptional.get();


            // =================================================
            // GET BUS FROM TRAVEL
            // =================================================

            Buses bus = travel.getBus();

            if (bus == null) {

                return ResponseEntity
                        .status(400)
                        .body("Bus is not assigned to this travel");
            }


            // =================================================
            // CHECK SEAT NUMBER
            // =================================================

            if (passenger.seatno() > bus.getSeatCount()) {

                return ResponseEntity
                        .status(400)
                        .body(
                            "Invalid seat number. Bus has "
                            + bus.getSeatCount()
                            + " seats"
                        );
            }


            // =================================================
            // CHECK WHETHER SEAT IS ALREADY BOOKED
            // =================================================

            boolean seatBooked =
                    travelPassengerRepo
                    .existsByTravelIdAndSeatno(
                            passenger.travel_id(),
                            passenger.seatno()
                    );

            if (seatBooked) {

                return ResponseEntity
                        .status(409)
                        .body(
                            "Seat "
                            + passenger.seatno()
                            + " is already booked"
                        );
            }


            // =================================================
            // CREATE PASSENGER
            // =================================================

            TravelPassenger newPassenger =
                    new TravelPassenger(

                        travel,
                        user,
                        passenger.seatno(),
                        passenger.passengername(),
                        passenger.age(),
                        passenger.prooftype(),
                        passenger.proofno(),
                        passenger.gender()
                    );


            // =================================================
            // SAVE
            // =================================================

            travelPassengerRepo.save(newPassenger);


            return ResponseEntity
                    .status(201)
                    .body("Seat booked successfully");


        } catch (DataIntegrityViolationException e) {

            return ResponseEntity
                    .status(409)
                    .body("Seat is already booked");


        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body("Something went wrong");
        }
    }


    // =========================================================
    // GET ALL PASSENGERS
    // =========================================================

    public ResponseEntity<List<TravelPassengerRes>>
            getAllPassengers() {

        List<TravelPassenger> passengers =
                travelPassengerRepo.findAll();

        List<TravelPassengerRes> response =
                new ArrayList<>();


        for (TravelPassenger passenger : passengers) {

            Users user =
                    passenger.getUser();


            UserRes userResponse =
                    new UserRes(

                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPhone(),
                        user.getRole()
                    );


            TravelPassengerRes passengerResponse =
                    new TravelPassengerRes(

                        passenger.getId(),

                        passenger.getTravel().getId(),

                        userResponse,

                        passenger.getSeatno(),

                        passenger.getPassengername(),

                        passenger.getAge(),

                        passenger.getProoftype(),

                        passenger.getProofno(),

                        passenger.getGender()
                    );


            response.add(passengerResponse);
        }


        return ResponseEntity
                .status(200)
                .body(response);
    }


    // =========================================================
    // GET PASSENGER BY ID
    // =========================================================

    public ResponseEntity<?> getPassengerById(int id) {

        // -----------------------------------------------------
        // Validate ID
        // -----------------------------------------------------

        if (id <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Passenger Id");
        }


        // -----------------------------------------------------
        // Find Passenger
        // -----------------------------------------------------

        Optional<TravelPassenger> passengerOptional =
                travelPassengerRepo.findById(id);


        if (passengerOptional.isEmpty()) {

            return ResponseEntity
                    .status(404)
                    .body("Passenger not found");
        }


        TravelPassenger passenger =
                passengerOptional.get();


        // -----------------------------------------------------
        // Get User
        // -----------------------------------------------------

        Users user =
                passenger.getUser();


        UserRes userResponse =
                new UserRes(

                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getPhone(),
                    user.getRole()
                );


        // -----------------------------------------------------
        // Create Response
        // -----------------------------------------------------

        TravelPassengerRes response =
                new TravelPassengerRes(

                    passenger.getId(),

                    passenger.getTravel().getId(),

                    userResponse,

                    passenger.getSeatno(),

                    passenger.getPassengername(),

                    passenger.getAge(),

                    passenger.getProoftype(),

                    passenger.getProofno(),

                    passenger.getGender()
                );


        return ResponseEntity
                .status(200)
                .body(response);
    }


    // =========================================================
    // UPDATE PASSENGER
    // =========================================================

    public ResponseEntity<?> updatePassenger(
            int id,
            TravelPassengerRequest newPassenger) {

        // -----------------------------------------------------
        // Validate ID
        // -----------------------------------------------------

        if (id <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Passenger Id");
        }


        // -----------------------------------------------------
        // Find Existing Passenger
        // -----------------------------------------------------

        Optional<TravelPassenger> passengerOptional =
                travelPassengerRepo.findById(id);


        if (passengerOptional.isEmpty()) {

            return ResponseEntity
                    .status(404)
                    .body("Passenger not found");
        }


        try {

            TravelPassenger existingPassenger =
                    passengerOptional.get();


            // =================================================
            // UPDATE USER
            // =================================================

            if (newPassenger.user_id() > 0) {

                Optional<Users> userOptional =
                        userRepo.findById(
                                newPassenger.user_id()
                        );


                if (userOptional.isEmpty()) {

                    return ResponseEntity
                            .status(400)
                            .body("Invalid User Id");
                }


                existingPassenger.setUser(
                        userOptional.get()
                );
            }


            // =================================================
            // UPDATE SEAT
            // =================================================

            if (newPassenger.seatno() > 0) {

                Travel travel =
                        existingPassenger.getTravel();


                Buses bus =
                        travel.getBus();


                if (bus == null) {

                    return ResponseEntity
                            .status(400)
                            .body(
                                "Bus is not assigned to this travel"
                            );
                }


                // ---------------------------------------------
                // Check seat count
                // ---------------------------------------------

                if (newPassenger.seatno()
                        > bus.getSeatCount()) {

                    return ResponseEntity
                            .status(400)
                            .body("Invalid Seat Number");
                }


                // ---------------------------------------------
                // Check duplicate seat
                // ---------------------------------------------

                boolean seatAlreadyBooked =
                        travelPassengerRepo
                        .existsByTravelIdAndSeatno(

                            travel.getId(),

                            newPassenger.seatno()
                        );


                // Don't compare with itself
                if (seatAlreadyBooked &&
                    existingPassenger.getSeatno()
                        != newPassenger.seatno()) {

                    return ResponseEntity
                            .status(409)
                            .body(
                                "Seat "
                                + newPassenger.seatno()
                                + " is already booked"
                            );
                }


                existingPassenger.setSeatno(
                        newPassenger.seatno()
                );
            }


            // =================================================
            // UPDATE PASSENGER NAME
            // =================================================

            if (newPassenger.passengername() != null &&
                !newPassenger.passengername().isBlank()) {

                existingPassenger.setPassengername(
                        newPassenger.passengername()
                );
            }


            // =================================================
            // UPDATE AGE
            // =================================================

            if (newPassenger.age() > 0) {

                existingPassenger.setAge(
                        newPassenger.age()
                );
            }


            // =================================================
            // UPDATE PROOF TYPE
            // =================================================

            if (newPassenger.prooftype() != null) {

                existingPassenger.setProoftype(
                        newPassenger.prooftype()
                );
            }


            // =================================================
            // UPDATE PROOF NUMBER
            // =================================================

            if (newPassenger.proofno() != null &&
                !newPassenger.proofno().isBlank()) {

                existingPassenger.setProofno(
                        newPassenger.proofno()
                );
            }


            // =================================================
            // UPDATE GENDER
            // =================================================

            if (newPassenger.gender() != null) {

                existingPassenger.setGender(
                        newPassenger.gender()
                );
            }


            // =================================================
            // SAVE
            // =================================================

            travelPassengerRepo.save(
                    existingPassenger
            );


            return ResponseEntity
                    .status(200)
                    .body(
                        "Passenger details updated successfully"
                    );


        } catch (DataIntegrityViolationException e) {

            return ResponseEntity
                    .status(409)
                    .body("Seat is already booked");


        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body("Passenger updation failed");
        }
    }


    // =========================================================
    // DELETE PASSENGER / REJECT BOOKING
    // =========================================================

    public ResponseEntity<?> rejectBooking(int id) {

        // -----------------------------------------------------
        // Validate ID
        // -----------------------------------------------------

        if (id <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Passenger Id");
        }


        // -----------------------------------------------------
        // Find Booking
        // -----------------------------------------------------

        Optional<TravelPassenger> passengerOptional =
                travelPassengerRepo.findById(id);


        if (passengerOptional.isEmpty()) {

            return ResponseEntity
                    .status(404)
                    .body("Passenger booking not found");
        }


        try {

            TravelPassenger passenger =
                    passengerOptional.get();


            int seatNumber =
                    passenger.getSeatno();


            int travelId =
                    passenger.getTravel().getId();


            // -------------------------------------------------
            // Delete booking
            // -------------------------------------------------

            travelPassengerRepo.deleteById(id);


            return ResponseEntity
                    .status(200)
                    .body(
                        "Booking rejected successfully. "
                        + "Seat "
                        + seatNumber
                        + " is now available for Travel "
                        + travelId
                    );


        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body("Booking rejection failed");
        }
    }


    // =========================================================
    // TOTAL BOOKINGS
    // =========================================================

    public ResponseEntity<?> getTotalBookings(
            int travelId) {

        // -----------------------------------------------------
        // Validate Travel ID
        // -----------------------------------------------------

        if (travelId <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }


        // -----------------------------------------------------
        // Check Travel
        // -----------------------------------------------------

        if (!travelRepo.existsById(travelId)) {

            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }


        // -----------------------------------------------------
        // Count bookings
        // -----------------------------------------------------

        long totalBookings =
                travelPassengerRepo
                .countByTravelId(travelId);


        return ResponseEntity
                .status(200)
                .body(totalBookings);
    }


    // =========================================================
    // AVAILABLE SEATS
    // =========================================================

    public ResponseEntity<?> getAvailableSeats(
            int travelId) {

        // -----------------------------------------------------
        // Validate Travel ID
        // -----------------------------------------------------

        if (travelId <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }


        // -----------------------------------------------------
        // Find Travel
        // -----------------------------------------------------

        Optional<Travel> travelOptional =
                travelRepo.findById(travelId);


        if (travelOptional.isEmpty()) {

            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }


        Travel travel =
                travelOptional.get();


        // -----------------------------------------------------
        // Get Bus
        // -----------------------------------------------------

        Buses bus =
                travel.getBus();


        if (bus == null) {

            return ResponseEntity
                    .status(400)
                    .body(
                        "Bus is not assigned to this travel"
                    );
        }


        // -----------------------------------------------------
        // Total Seats
        // -----------------------------------------------------

        int totalSeats =
                bus.getSeatCount();


        // -----------------------------------------------------
        // Get Booked Passengers
        // -----------------------------------------------------

        List<TravelPassenger> passengers =
                travelPassengerRepo
                .findByTravelId(travelId);


        // -----------------------------------------------------
        // Get Booked Seats
        // -----------------------------------------------------

        List<Integer> bookedSeats =
                new ArrayList<>();


        for (TravelPassenger passenger : passengers) {

            bookedSeats.add(
                    passenger.getSeatno()
            );
        }


        // -----------------------------------------------------
        // Find Available Seats
        // -----------------------------------------------------

        List<Integer> availableSeats =
                new ArrayList<>();


        for (int seat = 1;
             seat <= totalSeats;
             seat++) {

            if (!bookedSeats.contains(seat)) {

                availableSeats.add(seat);
            }
        }


        // -----------------------------------------------------
        // Counts
        // -----------------------------------------------------

        int bookedCount =
                bookedSeats.size();


        int availableCount =
                availableSeats.size();


        // -----------------------------------------------------
        // Create Response
        // -----------------------------------------------------

        SeatAvailabilityRes response =
                new SeatAvailabilityRes(

                    travelId,

                    totalSeats,

                    bookedCount,

                    availableCount,

                    availableSeats
                );


        return ResponseEntity
                .status(200)
                .body(response);
    }


    // =========================================================
    // TRAVEL DETAILS + BUS + ALL BOOKED USERS
    // =========================================================

    public ResponseEntity<?> getTravelDetails(
            int travelId) {

        // -----------------------------------------------------
        // 1. VALIDATE TRAVEL ID
        // -----------------------------------------------------

        if (travelId <= 0) {

            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }


        // -----------------------------------------------------
        // 2. FIND TRAVEL
        // -----------------------------------------------------

        Optional<Travel> travelOptional =
                travelRepo.findById(travelId);


        if (travelOptional.isEmpty()) {

            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }


        Travel travel =
                travelOptional.get();


        // -----------------------------------------------------
        // 3. GET BUS
        // -----------------------------------------------------

        Buses bus =
                travel.getBus();


        if (bus == null) {

            return ResponseEntity
                    .status(400)
                    .body(
                        "Bus is not assigned to this travel"
                    );
        }


        // -----------------------------------------------------
        // 4. GET ALL PASSENGERS FOR THIS TRAVEL
        // -----------------------------------------------------

        List<TravelPassenger> passengers =
                travelPassengerRepo
                .findByTravelId(travelId);


        // -----------------------------------------------------
        // 5. CREATE PASSENGER RESPONSE LIST
        // -----------------------------------------------------

        List<BookedPassengerRes> passengerResponses =
                new ArrayList<>();


        for (TravelPassenger passenger : passengers) {

            Users user =
                    passenger.getUser();


            // -----------------------------------------------
            // Create booked passenger response
            // -----------------------------------------------

            BookedPassengerRes passengerResponse =
                    new BookedPassengerRes(

                        user.getId(),

                        user.getName(),

                        user.getEmail(),

                        user.getPhone(),

                        passenger.getSeatno(),

                        passenger.getPassengername(),

                        passenger.getAge(),

                        passenger.getGender(),

                        passenger.getProoftype(),

                        passenger.getProofno()
                    );


            passengerResponses.add(
                    passengerResponse
            );
        }


        // -----------------------------------------------------
        // 6. CREATE FINAL TRAVEL RESPONSE
        // -----------------------------------------------------

        TravelDetailsRes response =
                new TravelDetailsRes(

                    travel.getId(),

                    bus.getId(),

                    bus.getBusNo(),

                    bus.getBus_name(),
                    
                    bus.getSeatCount(),

                    travel.getDate(),

                    travel.getStartTime(),

                    travel.getEndTime(),

                    travel.getSource(),

                    travel.getDestination(),

                    passengerResponses
                );


        // -----------------------------------------------------
        // 7. RETURN RESPONSE
        // -----------------------------------------------------

        return ResponseEntity
                .status(200)
                .body(response);
    }
    
    
    // =========================================================
    // BOOK MULTIPLE SEATS
    // =========================================================
    private boolean isSleeperSeat(int seatNo, int totalSeats) {
        int half = (int) Math.ceil(totalSeats / 2.0);
        if (seatNo > half) return true; // Upper deck is all sleepers
        int lowerIndex = seatNo - 1;     // Lower deck: col 0 is single sleeper, cols 1 & 2 are double seater
        return (lowerIndex % 3 == 0);
    }

    private int getPartnerSeatNo(int seatNo, int totalSeats) {
        int half = (int) Math.ceil(totalSeats / 2.0);
        int idxInDeck = (seatNo <= half) ? (seatNo - 1) : (seatNo - half - 1);
        int col = idxInDeck % 3;
        if (col == 0) return -1;         // Single row -> no gender check
        if (col == 1) return seatNo + 1; // Left of pair -> partner is right
        return seatNo - 1;               // Right of pair -> partner is left
    }

    @org.springframework.transaction.annotation.Transactional
    public ResponseEntity<?> bookMultipleSeats(com.example.busbooking.response_object.MultiBookingRequest req) {
        if (req.travel_id() <= 0 || req.user_id() <= 0 || req.passengers() == null || req.passengers().isEmpty()) {
            return ResponseEntity.status(400).body("Travel ID, User ID, and at least one passenger are required");
        }

        Travel travel = travelRepo.findById(req.travel_id()).orElse(null);
        if (travel == null) return ResponseEntity.status(404).body("Travel not found");

        Users user = userRepo.findById(req.user_id()).orElse(null);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        int totalSeats = travel.getBus().getSeatCount();
        List<TravelPassenger> existingPassengers = travelPassengerRepo.findByTravelId(req.travel_id());
        double totalAmount = 0;

        for (com.example.busbooking.response_object.MultiBookingRequest.SeatPassengerItem item : req.passengers()) {
            if (item.seatno() <= 0 || item.seatno() > totalSeats) {
                return ResponseEntity.status(400).body("Invalid seat number: " + item.seatno());
            }
            if (item.passengername() == null || item.passengername().isBlank() || item.age() <= 0 || item.gender() == null) {
                return ResponseEntity.status(400).body("Complete details required for seat " + item.seatno());
            }
            boolean alreadyBooked = existingPassengers.stream().anyMatch(p -> p.getSeatno() == item.seatno());
            if (alreadyBooked) {
                return ResponseEntity.status(409).body("Seat " + item.seatno() + " is already booked");
            }

            // Gender evaluation ONLY for paired seating/sleeping when booked by a different user ID
            int partnerSeat = getPartnerSeatNo(item.seatno(), totalSeats);
            if (partnerSeat != -1) {
                for (TravelPassenger ep : existingPassengers) {
                    if (ep.getSeatno() == partnerSeat && ep.getUser().getId() != req.user_id()) {
                        if (ep.getGender() == com.example.busbooking.models.Gender.FEMALE
                                && item.gender() == com.example.busbooking.models.Gender.MALE) {
                            return ResponseEntity.status(409).body(
                                "Ladies Safety Rule: Seat/Berth " + item.seatno()
                                + " is next to a Female passenger (" + partnerSeat + ") booked by another account."
                            );
                        }
                    }
                }
            }

            double seatFare = isSleeperSeat(item.seatno(), totalSeats)
                    ? (travel.getSleeperPrice() > 0 ? travel.getSleeperPrice() : travel.getPrice())
                    : travel.getPrice();

            TravelPassenger tp = new TravelPassenger(
                travel, user, item.seatno(), item.passengername(),
                item.age(), item.prooftype(), item.proofno(), item.gender()
            );
            tp.setPrice(seatFare);
            travelPassengerRepo.save(tp);
            existingPassengers.add(tp);
            totalAmount += seatFare;
        }

        return ResponseEntity.status(201).body(
            "Booked " + req.passengers().size() + " seat(s) successfully! Total Paid: ₹" + totalAmount
        );
    }

    public ResponseEntity<?> getSeatMap(int travelId) {
        Travel travel = travelRepo.findById(travelId).orElse(null);
        if (travel == null) return ResponseEntity.status(404).body("Travel not found");

        int totalSeats = travel.getBus().getSeatCount();
        List<TravelPassenger> booked = travelPassengerRepo.findByTravelId(travelId);
        List<com.example.busbooking.response_object.SeatMapRes.SeatStatus> seatList = new ArrayList<>();

        for (int s = 1; s <= totalSeats; s++) {
            final int seatNum = s;
            TravelPassenger match = booked.stream().filter(p -> p.getSeatno() == seatNum).findFirst().orElse(null);
            if (match != null) {
                seatList.add(new com.example.busbooking.response_object.SeatMapRes.SeatStatus(
                    s, true, match.getGender(), match.getUser().getId()
                ));
            } else {
                seatList.add(new com.example.busbooking.response_object.SeatMapRes.SeatStatus(s, false, null, null));
            }
        }

        double sleeper = travel.getSleeperPrice() > 0 ? travel.getSleeperPrice() : travel.getPrice();
        return ResponseEntity.ok(new com.example.busbooking.response_object.SeatMapRes(
            travelId, totalSeats, booked.size(), totalSeats - booked.size(),
            travel.getPrice(), sleeper, seatList
        ));
    }


    
    
}
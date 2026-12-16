package com.example.busbooking.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.busbooking.models.Buses;
import com.example.busbooking.models.Role;
import com.example.busbooking.models.Travel;
import com.example.busbooking.models.Users;
import com.example.busbooking.repository.BusRepo;
import com.example.busbooking.repository.TravelPassengerRepo;
import com.example.busbooking.repository.TravelRepo;
import com.example.busbooking.repository.UserRepo;
import com.example.busbooking.response_object.BusRes;
import com.example.busbooking.response_object.TravelRequest;
import com.example.busbooking.response_object.TravelRes;
import com.example.busbooking.response_object.UserRes;

@Service
public class TravelService {

    @Autowired
    TravelRepo travelRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    BusRepo busRepo;
    
    @Autowired
    TravelPassengerRepo travelPassengerRepo;


    // =========================================================
    // CREATE TRAVEL
    // =========================================================

    public ResponseEntity<String> CreateTravel(TravelRequest travel) {

        try {

            // Find user using user ID
            Optional<Users> exu = userRepo.findById(travel.user());

            if (exu.isEmpty()) {
                return ResponseEntity
                        .status(400)
                        .body("Invalid User Id");
            }

            // Find bus using bus ID
            Optional<Buses> exb = busRepo.findById(travel.bus());

            if (exb.isEmpty()) {
                return ResponseEntity
                        .status(400)
                        .body("Invalid Bus Id");
            }

            Users user = exu.get();
            Buses bus = exb.get();

            // Only ADMIN or SUPER_ADMIN can create travel
            if (user.getRole() != Role.ADMIN && user.getRole() != Role.SUPER_ADMIN) {
                return ResponseEntity
                        .status(403)
                        .body("Access denied");
            }

            // Create Travel object
            Travel t = new Travel(
                    bus,
                    user,
                    travel.date(),
                    travel.startTime(),
                    travel.endTime(),
                    travel.source(),
                    travel.destination()
            );

            // Set ticket price
            t.setPrice(travel.price());
            
            t.setPrice(travel.price());
            t.setSleeperPrice(travel.sleeperPrice());


            // Save into database
            travelRepo.save(t);

            return ResponseEntity
                    .status(201)
                    .body("Travel created successfully");

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body("Something went wrong");
        }
    }

    // =========================================================
    // GET ALL TRAVELS
    // =========================================================

    public ResponseEntity<List<TravelRes>> getAllTravelService() {

        // Get all Travel records from database
        List<Travel> travels = travelRepo.findAll();

        // List that will contain our response objects
        List<TravelRes> travelResponse = new ArrayList<>();

        // Loop through every travel
        for (Travel travel : travels) {

            // =================================================
            // USER
            // =================================================

            Users user = travel.getUser();

            UserRes userResponse = new UserRes(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getPhone(),
                    user.getRole()
            );

            // =================================================
            // BUS
            // =================================================

            Buses bus = travel.getBus();

            Users busUser = bus.getUser();

            UserRes busUserResponse = new UserRes(
                    busUser.getId(),
                    busUser.getName(),
                    busUser.getEmail(),
                    busUser.getPhone(),
                    busUser.getRole()
            );

            BusRes busResponse = new BusRes(
                    bus.getId(),
                    bus.getBusNo(),
                    bus.getBus_name(),
                    bus.getType(),
                    bus.getSeatCount(),
                    busUserResponse
            );

            // =================================================
            // AVAILABLE SEATS & TRAVEL RESPONSE
            // =================================================

            int bookedCount = (int) travelPassengerRepo.countByTravelId(travel.getId());
            int availableSeats = bus.getSeatCount() - bookedCount;

            TravelRes response = new TravelRes(
                    travel.getId(),
                    busResponse,
                    travel.getDate(),
                    travel.getStartTime(),
                    travel.getEndTime(),
                    travel.getSource(),
                    travel.getDestination(),
                    travel.getPrice(),
                    travel.getSleeperPrice(),
                    availableSeats
            );


            // Add response to list
            travelResponse.add(response);
        }

        return ResponseEntity
                .status(200)
                .body(travelResponse);
    }


    // =========================================================
    // GET TRAVEL BY ID
    // =========================================================

    public ResponseEntity<?> getTravelByIdService(int id) {

        // Validate ID
        if (id <= 0) {
            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }

        // Search travel
        Optional<Travel> travel = travelRepo.findById(id);

        // Travel doesn't exist
        if (travel.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }

        // Get Travel object
        Travel t = travel.get();

        // =================================================
        // USER
        // =================================================

        Users user = t.getUser();

        UserRes userResponse = new UserRes(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );

        // =================================================
        // BUS
        // =================================================

        Buses bus = t.getBus();

        Users busUser = bus.getUser();

        UserRes busUserResponse = new UserRes(
                busUser.getId(),
                busUser.getName(),
                busUser.getEmail(),
                busUser.getPhone(),
                busUser.getRole()
        );

        BusRes busResponse = new BusRes(
                bus.getId(),
                bus.getBusNo(),
                bus.getBus_name(),
                bus.getType(),
                bus.getSeatCount(),
                busUserResponse
        );

        // =================================================
        // AVAILABLE SEATS & CREATE RESPONSE
        // =================================================

        int bookedCount = (int) travelPassengerRepo.countByTravelId(t.getId());
        int availableSeats = bus.getSeatCount() - bookedCount;

        TravelRes response = new TravelRes(
                t.getId(),
                busResponse,
                t.getDate(),
                t.getStartTime(),
                t.getEndTime(),
                t.getSource(),
                t.getDestination(),
                t.getPrice(),
                t.getSleeperPrice(),
                availableSeats
        );


        return ResponseEntity
                .status(200)
                .body(response);
    }


    // =========================================================
    // UPDATE TRAVEL
    // =========================================================

    public ResponseEntity<?> updateTravelById(
            int id,
            TravelRequest newTravel) {

        // Validate ID
        if (id <= 0) {
            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }

        // Find existing travel
        Optional<Travel> travel = travelRepo.findById(id);

        if (travel.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }

        try {

            Travel existingTravel = travel.get();

            // =================================================
            // UPDATE BUS
            // =================================================

            if (newTravel.bus() > 0) {

                Optional<Buses> bus =
                        busRepo.findById(newTravel.bus());

                if (bus.isEmpty()) {
                    return ResponseEntity
                            .status(400)
                            .body("Invalid Bus Id");
                }

                existingTravel.setBus(bus.get());
            }

            // =================================================
            // UPDATE USER
            // =================================================

            if (newTravel.user() > 0) {

                Optional<Users> user =
                        userRepo.findById(newTravel.user());

                if (user.isEmpty()) {
                    return ResponseEntity
                            .status(400)
                            .body("Invalid User Id");
                }

                if (user.get().getRole() != Role.ADMIN && user.get().getRole() != Role.SUPER_ADMIN) {
                    return ResponseEntity
                            .status(403)
                            .body("User is not an admin");
                }

                existingTravel.setUser(user.get());
            }

            // =================================================
            // UPDATE DATE
            // =================================================

            if (newTravel.date() != null) {
                existingTravel.setDate(newTravel.date());
            }

            // =================================================
            // UPDATE START TIME
            // =================================================

            if (newTravel.startTime() != null) {
                existingTravel.setStartTime(newTravel.startTime());
            }

            // =================================================
            // UPDATE END TIME
            // =================================================

            if (newTravel.endTime() != null) {
                existingTravel.setEndTime(newTravel.endTime());
            }

            // =================================================
            // UPDATE SOURCE
            // =================================================

            if (newTravel.source() != null) {
                existingTravel.setSource(newTravel.source());
            }

            // =================================================
            // UPDATE DESTINATION
            // =================================================

            if (newTravel.destination() != null) {
                existingTravel.setDestination(
                        newTravel.destination()
                );
            }

            // =================================================
            // UPDATE PRICE
            // =================================================

            if (newTravel.price() > 0) {
                existingTravel.setPrice(newTravel.price());
            }
            

            if (newTravel.price() > 0) {
                existingTravel.setPrice(newTravel.price());
            }
            if (newTravel.sleeperPrice() > 0) {
                existingTravel.setSleeperPrice(newTravel.sleeperPrice());
            }

            
            // Save updated object
            travelRepo.save(existingTravel);

            return ResponseEntity
                    .status(200)
                    .body("Travel details updated successfully");

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(400)
                    .body("Travel updation failed");
        }
    }


    // =========================================================
    // DELETE TRAVEL
    // =========================================================

    public ResponseEntity<?> deleteTravelById(int id) {

        // Validate ID
        if (id <= 0) {
            return ResponseEntity
                    .status(400)
                    .body("Invalid Travel Id");
        }


        // Check whether travel exists
        if (!travelRepo.existsById(id)) {
            return ResponseEntity
                    .status(404)
                    .body("Travel not found");
        }


        try {

            // Delete travel
            travelRepo.deleteById(id);

            return ResponseEntity
                    .status(200)
                    .body("Travel deleted successfully");

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(400)
                    .body("Travel deletion failed");
        }
    }
}
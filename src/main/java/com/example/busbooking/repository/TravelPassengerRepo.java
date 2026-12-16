// TravelPassengerRepo.java

package com.example.busbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.busbooking.models.TravelPassenger;

public interface TravelPassengerRepo
        extends JpaRepository<TravelPassenger, Integer> {

    boolean existsByTravelIdAndSeatno(
            int travelId,
            int seatno
    );

    long countByTravelId(
            int travelId
    );

    List<TravelPassenger> findByTravelId(
            int travelId
    );
}
package com.example.busbooking.response_object;

import com.example.busbooking.models.Gender;
import com.example.busbooking.models.ProofType;

public record TravelPassengerRes(int id,

        int travel_id,

        UserRes user,

        int seatno,

        String passengername,

        int age,

        ProofType prooftype,

        String proofno,

        Gender gender
) {

}

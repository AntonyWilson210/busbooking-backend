package com.example.busbooking.response_object;

import com.example.busbooking.models.Gender;
import com.example.busbooking.models.ProofType;

public record TravelPassengerRequest(int travel_id,

        int user_id,

        int seatno,

        String passengername,

        int age,

        ProofType prooftype,

        String proofno,

        Gender gender) {

}

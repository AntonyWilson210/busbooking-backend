package com.example.busbooking.response_object;

import java.util.List;
import com.example.busbooking.models.Gender;
import com.example.busbooking.models.ProofType;

public record MultiBookingRequest(
    int travel_id,
    int user_id,
    List<SeatPassengerItem> passengers
) {
    public record SeatPassengerItem(
        int seatno,
        String passengername,
        int age,
        ProofType prooftype,
        String proofno,
        Gender gender
    ) {}
}

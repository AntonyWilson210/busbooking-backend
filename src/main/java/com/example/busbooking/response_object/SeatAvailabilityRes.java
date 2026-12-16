package com.example.busbooking.response_object;

import java.util.List;

public record SeatAvailabilityRes(
        int travel_id,

        int total_seats,

        int booked_seats,

        int available_seats,

        List<Integer> available_seat_numbers
) {

}

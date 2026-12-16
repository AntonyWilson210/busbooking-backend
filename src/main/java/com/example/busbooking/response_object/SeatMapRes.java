package com.example.busbooking.response_object;

import java.util.List;
import com.example.busbooking.models.Gender;

public record SeatMapRes(
    int travelId,
    int totalSeats,
    int bookedCount,
    int availableCount,
    double seaterPrice,
    double sleeperPrice,
    List<SeatStatus> seats
) {
    public record SeatStatus(
        int seatNo,
        boolean booked,
        Gender gender,
        Integer bookedByUserId
    ) {}
}

package com.example.busbooking.response_object;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record TravelDetailsRes(

        int travelId,

        int busId,
        String busNo,
        String busName,
        int seatCount,

        LocalDate date,
        LocalTime startTime,
        LocalTime endTime,

        String source,
        String destination,

        List<BookedPassengerRes> passengers

) {
}
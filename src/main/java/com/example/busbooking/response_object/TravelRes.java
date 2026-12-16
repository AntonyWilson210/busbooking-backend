package com.example.busbooking.response_object;

import java.time.LocalDate;
import java.time.LocalTime;

public record TravelRes(
    int id,
    BusRes bus,
    LocalDate date,
    LocalTime startTime,
    LocalTime endTime,
    String source,
    String destination,
    double price,
    double sleeperPrice,
    int availableSeats
) {}


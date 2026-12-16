package com.example.busbooking.response_object;

public record BusRes(int id,
        String busNo,
        String bus_name,
        String type,
        int seatCount,
        UserRes user) {

}

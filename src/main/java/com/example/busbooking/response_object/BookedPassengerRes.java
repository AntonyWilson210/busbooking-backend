package com.example.busbooking.response_object;

import com.example.busbooking.models.Gender;
import com.example.busbooking.models.ProofType;

public record BookedPassengerRes(

        int userId,

        String userName,

        String email,

        String phone,

        int seatNo,

        String passengerName,

        int age,

        Gender gender,

        ProofType proofType,

        String proofNo

) {

}
package com.example.busbooking.response_object;

import com.example.busbooking.models.Role;

public record UserRes(int id, String name, String email, String phone, Role role) {

	

}

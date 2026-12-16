package com.example.busbooking.response_object;

import com.example.busbooking.models.Role;

public class UserResponse {
	
	private final int id;
	private final String name;
	private final String email ;
	private final String phone;
	private final Role role ;
	
	public UserResponse(int id, String name, String email, String phone, Role role) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.role = role;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public Role getRole() {
		return role;
	}


}
//Data Transfer Object(DTO)

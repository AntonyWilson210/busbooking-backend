package com.example.busbooking.controllers;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.busbooking.models.Users;
import com.example.busbooking.response_object.LoginRequest;
import com.example.busbooking.response_object.UserRes;
import com.example.busbooking.response_object.UserResponse;
import com.example.busbooking.services.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/health")
	public String health() {
		return "Bus Booking server running...";
	}
	

	@PostMapping
	public ResponseEntity<String> createUser(@RequestBody Users user){
		return userService.createUser(user);
		
	}
	/*
	@GetMapping
	public ResponseEntity<List<UserResponse>> getAllUser(){
		
		return userService.getAllUserService();
	}*/
	
	@GetMapping
	public ResponseEntity<List<UserRes>> getAllUser(){
		
		return userService.getAllUserService();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable int id) {
	System.out.println(id);
	return userService.getUserByIdService(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUserById(@PathVariable int id){
		
		return userService.deleteUserById(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateUserById(@RequestBody Users user,@PathVariable int id) {

	return userService.updateUserById(id,user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest log) {
		return userService.loginService(log);

	    // login logic here

	}
	
	
}

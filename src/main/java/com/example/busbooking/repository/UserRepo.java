package com.example.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.busbooking.models.Users;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
	
	//derived query method 
	Users findByEmail(String email);
	
}

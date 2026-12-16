package com.example.busbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BusbookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BusbookingApplication.class, args);
	}

}
/*
 
  Jakarta EE - Large collection of Java enterprise specifications
  
  Jakarta Persistence - Specification/API for persistence and ORM
  
  Hibernate - Implementation that performs ORM/database mapping
  
 
  Entity - Treat this Java class as a database entity(user.java into user table)
  
  @GeneratedValue(@GeneratedValue(strategy = GenerationType.IDENTITY))-This generally means the database generates the ID.
  
  
  
 */
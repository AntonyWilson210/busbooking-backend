package com.example.busbooking.response_object;

import java.time.LocalDate;
import java.time.LocalTime;

public record TravelRequest(
    int bus,
    int user,
    LocalDate date,
    LocalTime startTime,
    LocalTime endTime,
    String source,
    String destination,
    double price,
    double sleeperPrice
) {}

	/*
	  private Buses bus;

	    
	    private Users user;

	    private LocalDate date;

	    private LocalTime startTime;

	    private LocalTime endTime;

	    private String source;

	    private String destination;
	 */


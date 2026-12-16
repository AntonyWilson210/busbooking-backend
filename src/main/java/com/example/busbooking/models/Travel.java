package com.example.busbooking.models;


import java.time.LocalDate;
import java.time.LocalTime;

import org.apache.catalina.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Travel {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @ManyToOne
	    @JoinColumn(name = "bus_id")
	    private Buses bus;

	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private Users user;

	    private LocalDate date;

	    private LocalTime startTime;

	    private LocalTime endTime;

	    private String source;

	    private String destination;
	    
	 // In Travel.java — add field, update constructor, and add getter/setter:
	    private double price;

	    public double getPrice() { return price; }
	    public void setPrice(double price) { this.price = price; }
	    
	    private double sleeperPrice;

	    public double getSleeperPrice() {
	        return sleeperPrice;
	    }

	    public void setSleeperPrice(double sleeperPrice) {
	        this.sleeperPrice = sleeperPrice;
	    }



	    
		public Travel() {
	        super();
	    }

	    public Travel(Buses bus, Users user, LocalDate date,
	                  LocalTime startTime, LocalTime endTime,
	                  String source, String destination ) {

	        super();

	        this.bus = bus;
	        this.user = user;
	        this.date = date;
	        this.startTime = startTime;
	        this.endTime = endTime;
	        this.source = source;
	        this.destination = destination;
	       
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public Buses getBus() {
	        return bus;
	    }

	    public void setBus(Buses bus) {
	        this.bus = bus;
	    }

	    public Users getUser() {
	        return user;
	    }

	    public void setUser(Users user) {
	        this.user = user;
	    }

	    public LocalDate getDate() {
	        return date;
	    }

	    public void setDate(LocalDate date) {
	        this.date = date;
	    }

	    public LocalTime getStartTime() {
	        return startTime;
	    }

	    public void setStartTime(LocalTime startTime) {
	        this.startTime = startTime;
	    }

	    public LocalTime getEndTime() {
	        return endTime;
	    }

	    public void setEndTime(LocalTime endTime) {
	        this.endTime = endTime;
	    }

	    public String getSource() {
	        return source;
	    }

	    public void setSource(String source) {
	        this.source = source;
	    }

	    public String getDestination() {
	        return destination;
	    }

	    public void setDestination(String destination) {
	        this.destination = destination;
	    }
	    
	   
	    


}

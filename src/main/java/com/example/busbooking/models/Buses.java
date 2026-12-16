package com.example.busbooking.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Buses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String busNo;
    
    private String bus_name;

    private String type;

    private int seatCount;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    public Buses() {
        super();
    }

 

    public Buses(String busNo, String bus_name, String type, int seatCount, Users user) {
		super();
	
		this.busNo = busNo;
		this.bus_name = bus_name;
		this.type = type;
		this.seatCount = seatCount;
		this.user = user;
	}



	public String getBus_no() {
		return busNo;
	}



	public void setBus_no(String busNo) {
		this.busNo = busNo;
	}



	public String getBus_name() {
		return bus_name;
	}



	public void setBus_name(String bus_name) {
		this.bus_name = bus_name;
	}



	public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }



	public String getBusNo() {
		return busNo;
	}



	public void setBusNo(String busNo) {
		this.busNo = busNo;
	}


}

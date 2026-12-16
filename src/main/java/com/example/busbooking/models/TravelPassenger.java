package com.example.busbooking.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
	    name = "passengers",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            name = "unique_travel_seat",
	            columnNames = {"travel_id", "seatno"}
	        )
	    }
	)
public class TravelPassenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "travel_id")
    private Travel travel;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    private int seatno;

    private String passengername;

    private int age;
    @Enumerated(EnumType.STRING)
    private ProofType prooftype;

    private String proofno;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
 // In TravelPassenger.java — add field and getter/setter:
    private double price;

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }


    public TravelPassenger() {
        super();
    }

    public TravelPassenger(Travel travel, Users user, int seatno,
                           String passengername, int age,
                            ProofType prooftype, String proofno,
                           Gender gender) {

        super();

        this.travel = travel;
        this.user = user;
        this.seatno = seatno;
        this.passengername = passengername;
        this.age = age;
        this.prooftype = prooftype;
        this.proofno = proofno;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Travel getTravel() {
        return travel;
    }

    public void setTravel(Travel travel) {
        this.travel = travel;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public int getSeatno() {
        return seatno;
    }

    public void setSeatno(int seatno) {
        this.seatno = seatno;
    }

    public String getPassengername() {
        return passengername;
    }

    public void setPassengername(String passengername) {
        this.passengername = passengername;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public ProofType getProoftype() {
        return prooftype;
    }

    public void setProoftype(ProofType prooftype) {
        this.prooftype = prooftype;
    }

    public String getProofno() {
        return proofno;
    }

    public void setProofno(String proofno) {
        this.proofno = proofno;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}
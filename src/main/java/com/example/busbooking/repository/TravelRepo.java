package com.example.busbooking.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.busbooking.models.Buses;
import com.example.busbooking.models.Travel;

@Repository
public interface TravelRepo  extends JpaRepository<Travel,Integer> {
	
	

}

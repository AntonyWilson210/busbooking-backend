package com.example.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.busbooking.models.Buses;


@Repository
public interface BusRepo extends JpaRepository<Buses,Integer>{
	
	
	
	Buses findByBusNo(String busNo);


}

package com.example.busbooking.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.busbooking.models.Buses;
import com.example.busbooking.models.Role;
import com.example.busbooking.models.Users;
import com.example.busbooking.repository.BusRepo;
import com.example.busbooking.repository.UserRepo;
import com.example.busbooking.response_object.BusRequest;
import com.example.busbooking.response_object.BusRes;
import com.example.busbooking.response_object.UserRes;



@Service
public class BusService {
	
	
	@Autowired
	BusRepo busRepo;
	@Autowired
	UserRepo userRepo;
	
	
	//create the bus
	public ResponseEntity<String> createBus(BusRequest bus){
		
		if(bus.busNo()==null|| bus.user_id()==0 || bus.bus_name()==null || bus.seatCount()==0 ) {
			
			return ResponseEntity.status(400).body("Bus detail requried?");
			
		}
		
		

		try {
			
			Optional<Users> ex =  userRepo.findById(bus.user_id());
			if(ex.isEmpty()) {
				return  ResponseEntity.status(400).body("Invalid User Id");
			}
			
			Users user = ex.get();
			
			if (user.getRole() != Role.ADMIN && user.getRole() != Role.SUPER_ADMIN) {
			    return ResponseEntity.status(403).body("Access denied");
			}

			
			Buses newBus = new Buses(bus.busNo(),
					bus.bus_name(),bus.type(),bus.seatCount() ,user);
			
			busRepo.save(newBus);
			
			
			return ResponseEntity.status(200).body("Bus created successfully");
		} catch (Exception e) {
			return ResponseEntity.status(400).body("Bus creation failed");
		}
		
		}
	
	//get all the bus
public ResponseEntity<List<BusRes>> getAllBusService(){
		
		List<Buses> buses= busRepo.findAll();
		
		List<BusRes> busResponse = new ArrayList<BusRes>();
		
		
			


	    for (Buses bus : buses) {

	    	Users user = bus.getUser();

	        UserRes userResponse = new UserRes(
	                user.getId(),
	                user.getName(),
	                user.getEmail(),
	                user.getPhone(),
	                user.getRole()
	        );

	        BusRes response = new BusRes(
	                bus.getId(),
	                bus.getBusNo(),
	                bus.getBus_name(),
	                bus.getType(),
	                bus.getSeatCount(),
	                userResponse
	        );


	        busResponse.add(response);
			
			
			
		
		
		
		
		
	}
	    
		
	    return ResponseEntity.status(200).body(busResponse);
		
		
	}
//get by id
public ResponseEntity<?> getBusByIdService(int id) {

    if (id <= 0) {
        return ResponseEntity.status(400).body("Invalid Bus Id");
    }

    Optional<Buses> bus = busRepo.findById(id);

    if (bus.isPresent()) {
    	 Buses b = bus.get();
    	 Users user = b.getUser();
    	UserRes userResponse = new UserRes(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
        

        BusRes response = new BusRes(
                b.getId(),
                b.getBusNo(),
                b.getBus_name(),
                b.getType(),
                b.getSeatCount(),
                userResponse
        );

        return ResponseEntity.status(200).body(response);
    }

    return ResponseEntity.status(404).body("Bus not found");
}


//delete by id
public ResponseEntity<?> deleteBusById(int id) {

    if (id <= 0) {
        return ResponseEntity.status(400).body("Invalid Bus Id");
    }

    if (!busRepo.existsById(id)) {
        return ResponseEntity.status(404).body("Bus not found");
    }

    try {

        busRepo.deleteById(id);

        return ResponseEntity.status(200)
                .body("Bus deleted successfully");

    } catch (Exception e) {

        return ResponseEntity.status(400)
                .body("Bus deletion failed");
    }
}

//update
public ResponseEntity<?> updateBusById(int id, BusRequest newBus) {

    if (id <= 0) {
        return ResponseEntity.status(400).body("Invalid Bus Id");
    }

    Optional<Buses> bus = busRepo.findById(id);

    if (bus.isEmpty()) {
        return ResponseEntity.status(404).body("Bus not found");
    }

    try {

        Buses existingBus = bus.get();

        if (newBus.busNo() != null) {
            existingBus.setBusNo(newBus.busNo());
        }

        if (newBus.bus_name() != null) {
            existingBus.setBus_name(newBus.bus_name());
        }

        if (newBus.type() != null) {
            existingBus.setType(newBus.type());
        }

        if (newBus.seatCount() > 0) {
            existingBus.setSeatCount(newBus.seatCount());
        }

        if (newBus.user_id() > 0) {

            Optional<Users> user = userRepo.findById(newBus.user_id());

            if (user.isEmpty()) {
                return ResponseEntity.status(400)
                        .body("Invalid User Id");
            }

            if (user.get().getRole() != Role.ADMIN && user.get().getRole() != Role.SUPER_ADMIN) {
                return ResponseEntity.status(403)
                        .body("User is not an admin");
            }


            existingBus.setUser(user.get());
        }

        busRepo.save(existingBus);

        return ResponseEntity.status(200)
                .body("Bus details updated successfully");

    } catch (Exception e) {

        return ResponseEntity.status(400)
                .body("Bus updation failed");
    }
}
}
	
	




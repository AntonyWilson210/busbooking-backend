package com.example.busbooking.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.busbooking.models.Role;
import com.example.busbooking.models.Users;
import com.example.busbooking.repository.UserRepo;
import com.example.busbooking.response_object.LoginRequest;
import com.example.busbooking.response_object.UserRes;
import com.example.busbooking.response_object.UserResponse;

@Service
public class UserService {
	
	
	@Autowired
	UserRepo userRepo;
	
	
	//creating the user
	public ResponseEntity<String> createUser (Users user) {
		
		
		if(user.getEmail()==null || user.getPassword()==null) {
			
			return ResponseEntity.status(400).body("Email & password Required") ;
		}
		

		
		Users exUser=  userRepo.findByEmail(user.getEmail());
	
		if(exUser!=null) {
			return ResponseEntity.status(400).body("Email Already Exist") ;
		}
		
		try {
			if (user.getRole() == null) {
				user.setRole(Role.USER);
			}
			userRepo.save(user);
			return ResponseEntity.status(201).body("User created successfully"); 
		} catch (Exception e) {
			return ResponseEntity.status(400).body("User creation failed"); 
		}

		
		
		
		
	}
	
	/*
	public ResponseEntity<List<UserResponse>> getAllUserService(){
		
		List<Users> users= userRepo.findAll();
		
		List<UserResponse> userResponse = new ArrayList<UserResponse>();
		
		for (Users u:users) {
			
			UserResponse up = new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getRole());
			
			userResponse.add(up); 
			
			
			
			
		}
		return ResponseEntity.status(200).body(userResponse);
		
		
		
		
	}
	*/
	
    public ResponseEntity<List<UserRes>> getAllUserService(){
		
		List<Users> users = userRepo.findAll();
		
		List<UserRes> userResponse = new ArrayList<UserRes>();
		
		for (Users u: users) {
			UserRes up = new UserRes(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getRole());
			userResponse.add(up); 
		}
		
		return ResponseEntity.status(200).body(userResponse);
	}
    
    
    
    public ResponseEntity<?> getUserByIdService( int id){
    	
    	if(id <=0) {
    		 return ResponseEntity.status(400).body("Invalid User Id");
    		
    	}
	
    	Optional<Users> u=	userRepo.findById(id);
    	
    	if(u.isPresent()) {
 		   Users u1 =  u.get();
 		   UserRes up = new UserRes(u1.getId(),u1.getName(),u1.getEmail(),u1.getPhone(),u1.getRole());
 		   return ResponseEntity.status(200).body(up);
 	   }
    	else {
 		   return ResponseEntity.status(400).body("Invalid User Id");
 	   }
    	
    }
    
    
    
    public ResponseEntity<?> deleteUserById(int id){
    	
    	try {
    		
    		userRepo.deleteById(id);
    		return ResponseEntity.status(200).body("deleted Successfully");
    		
    	}
    	catch(Exception e) {
    		return ResponseEntity.status(400).body("deleted failed");
    		
    	}
 
    	
    }
    
    public ResponseEntity<?> updateUserById(int id, Users newUser){
    	try {

    		if(id<=0) {
    		return ResponseEntity.status(400).body("Id is required");
    		}

    		  Optional<Users> u= userRepo.findById(id);
    		 
    		  if(u.isPresent()) {
    		  Users existUser =  u.get();
    		 
    		  if(newUser.getName()!=null)
    		  existUser.setName(newUser.getName());
    		  
    		  if(newUser.getEmail()!=null)
        		  existUser.setEmail(newUser.getEmail());
    		  if(newUser.getPhone()!=null)
        		  existUser.setPhone(newUser.getPhone());
    		  if(newUser.getPassword()!=null)
        		  existUser.setPassword(newUser.getPassword());
    		  if(newUser.getRole()!=null)
        		  existUser.setRole(newUser.getRole());
        		  
        		  
    		  
    		//   existUser.setName(newUser.getName()==null ? existUser.getName() : newUser.getName());
    		  
    		  userRepo.save(existUser);
    		  return ResponseEntity.status(200).body("User details Updated");
    		  }
    		  else {
    		  return ResponseEntity.status(400).body("Invalid User Id");
    		  }

    		}
    		catch(Exception e ) {
    		  return ResponseEntity.status(400).body("Updation failed");

    		}



    	 
    }
    
    public ResponseEntity<?> loginService (LoginRequest  log){
    	   
        try {

        Users user = userRepo.findByEmail(log.email());
       
        System.out.println(user.getEmail());
        System.out.println(user.getPassword());
        System.out.println(log);
       
        if(user!=null && user.getPassword().equals(log.password())) {
       
        UserRes userRes = new UserRes(user.getId(),
        user.getName(),user.getEmail(),user.getPhone(),user.getRole());
        return ResponseEntity.status(200).body(userRes);
        }
        return ResponseEntity.status(401).body("Invalid Credentials");
       
       
       
    } catch (Exception e) {
    return ResponseEntity.status(401).body("Login Failed");
    }
       

     
        }
    
    
    
    

}

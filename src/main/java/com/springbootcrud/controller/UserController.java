package com.springbootcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootcrud.custom.exception.BusinessException;
import com.springbootcrud.custom.exception.ControllerException;
import com.springbootcrud.entity.User;
import com.springbootcrud.service.UserService;

@RestController
@RequestMapping("users")
public class UserController {

	@Autowired
	UserService userService;
	
	// fetch all users
	@GetMapping
	public List<User> getAll(){
		
		return userService.getAll();
	}
	
	// fetch by Id
	@GetMapping("/{userId}")
	public ResponseEntity<Optional<User>>  getById(@PathVariable Integer userId) {
	    
	        return ResponseEntity.ok(userService.getById(userId));

	}

	
	// Create
	
	@PostMapping
	public ResponseEntity<?> createUser(@RequestBody User user) {
	    try {
	        User savedUser = userService.saveUser(user);
	        return ResponseEntity.ok(savedUser);
	    } catch (BusinessException e) {
	        ControllerException con = new ControllerException(e.getErrorCode(), e.getErrorMessage());
	        return new ResponseEntity<>(con, HttpStatus.BAD_REQUEST);
	    }
	}

	
	// Update
	@PutMapping("/{userId}")
   public Optional<User> update(@PathVariable Integer userId, @RequestBody User user) {
	   
	   return userService.updateUser(userId, user);
   }
	
   //delete
   
	@DeleteMapping("/{userId}")
   public ResponseEntity<Void> deleteUser(@PathVariable Integer userId) {
		
	   userService.deleteUser(userId);
	   
	   return ResponseEntity.noContent().build();
	}
	
	
	
	
	
	
	
	
	
	
}

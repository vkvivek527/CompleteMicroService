package com.api.usrservice.controller;

import java.util.List;

import org.apache.http.protocol.HTTP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.usrservice.entities.User;
import com.api.usrservice.services.UsrService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/users")
public class UsrController {
	
	@Autowired
	UsrService userService;
	
	@PostMapping
	public ResponseEntity<User> createHotel(@RequestBody User hotel){
		
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(hotel));
	}
	
	@GetMapping("/{userId}")
	//@CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback")
	//@Retry(name = "ratingHotelService" , fallbackMethod = "ratingHotelFallback")
	@RateLimiter(name = "ratingRateLimit", fallbackMethod = "ratingHotelFallback")
	public ResponseEntity<User> getHotel(@PathVariable String userId){
		User user = userService.get(userId);
		return ResponseEntity.ok(user);
	
	}
	//fallback method
	public ResponseEntity<User> ratingHotelFallback(String userId, Exception ex){
		User usr = new User();
		usr.setName("Fallback");
		usr.setEmail("fallback Email");
		usr.setAbout("Down due to maintaince");
		return new ResponseEntity<>(usr, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAll(){
		return ResponseEntity.ok(userService.getAll());
		
	}
}

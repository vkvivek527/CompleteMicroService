package com.api.usrservice.impl;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.api.usrservice.entities.Hotel;
import com.api.usrservice.entities.Rating;
import com.api.usrservice.entities.User;
import com.api.usrservice.exception.ResourceNotFoundException;
import com.api.usrservice.external.service.HotelService;
import com.api.usrservice.repositories.UsrRepository;
import com.api.usrservice.services.UsrService;

@Service
public class UsrServiceImpl implements UsrService {
	
	@Autowired
	private UsrRepository userRepository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;

	@Override
	public User create(User hotel) {
		String id = UUID.randomUUID().toString();
		hotel.setId(id);
		return userRepository.save(hotel);
	}

	@Override
	public List<User> getAll() {
		return userRepository.findAll();
	}

	@Override
	public User get(String id) {
		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("user with ID -> " + id +" not found on server !!"));
		
		//http://localhost:8084/ratings/users/f043c9e9-e8b9-491a-abfa-7e429e80ade2
		Rating[] ratingOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/" + user.getId(), Rating[].class);
		
		List<Rating> ratings = Arrays.stream(ratingOfUser).toList();
		
		List<Rating> rate = ratings.stream().map(rating ->{
			//api call to hotel service
			//ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/" + rating.getHotelId(), Hotel.class);
			
			//using feign client
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
			//set hotel of rating
		    rating.setHotel(hotel);
			
			//return rating
			//http://localhost:8083/hotels/46e28360-7afe-4016-ab85-f3458eee5b1f
						
			return rating;
			
		}).collect(Collectors.toList());
		
		user.setRatings(rate);
		return user;
	}

}

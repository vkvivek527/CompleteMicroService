package com.api.ratingservice.repositories;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.api.ratingservice.entities.Rating;

public interface RatingRepo extends MongoRepository<Rating, String>{
	
	List<Rating> findByUserId(String userId);
	List<Rating> findByHotelId(String hotelId);
	
}

package com.api.ratingservice.services;

import java.util.List;

import com.api.ratingservice.entities.Rating;

public interface RatingServices {
	
	Rating create(Rating rating);

	List<Rating> getAllRatings();
	
	List<Rating> getRatingByUserId(String userId);

	List<Rating> getRatingByHotelId(String hotelId);
}

package com.api.ratingservice.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.ratingservice.entities.Rating;
import com.api.ratingservice.repositories.RatingRepo;
import com.api.ratingservice.services.RatingServices;

@Service
public class RatingServiceImpl implements RatingServices{
	
	@Autowired 
	private RatingRepo repo;

	@Override
	public Rating create(Rating rating) {
		return repo.save(rating);
	}

	@Override
	public List<Rating> getAllRatings() {
		return repo.findAll();
	}

	@Override
	public List<Rating> getRatingByUserId(String userId) {
		return repo.findByUserId(userId);
	}

	@Override
	public List<Rating> getRatingByHotelId(String hotelId) {
		return repo.findByHotelId(hotelId);
	}

}

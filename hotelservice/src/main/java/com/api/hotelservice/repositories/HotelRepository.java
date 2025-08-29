package com.api.hotelservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.hotelservice.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String>{

}

package com.api.usrservice.services;

import java.util.List;

import com.api.usrservice.entities.User;

public interface UsrService {
	
	User create(User hotel);
	
	List<User> getAll();
	
	User get(String id);
}

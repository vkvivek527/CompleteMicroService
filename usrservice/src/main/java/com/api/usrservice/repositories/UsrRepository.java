package com.api.usrservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.usrservice.entities.User;

public interface UsrRepository extends JpaRepository<User, String>{

}

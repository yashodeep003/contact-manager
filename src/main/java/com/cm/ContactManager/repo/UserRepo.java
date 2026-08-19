package com.cm.ContactManager.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import com.cm.ContactManager.entities.Users;

public interface UserRepo extends JpaRepository<Users, String> {

	Users findByEmail(String username);
	
	

}

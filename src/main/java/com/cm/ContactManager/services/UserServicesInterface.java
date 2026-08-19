package com.cm.ContactManager.services;

import java.util.List;
import java.util.Optional;

import com.cm.ContactManager.entities.Users;

public interface UserServicesInterface {

	Users saveUser(Users users);
	
	Optional<Users> getUserById(String id);
	
	public Optional<Users> updateUser(Users users);
	
	void deleteUser(String id);
	
	boolean isUserExist(String id);
	
	List<Users> getAllUsers();
	
	Users getByEmail(String email);
	
}

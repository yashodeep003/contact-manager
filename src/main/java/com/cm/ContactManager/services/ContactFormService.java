package com.cm.ContactManager.services;

import java.util.List;

import org.springframework.data.domain.Page;

import com.cm.ContactManager.entities.Contact;
import com.cm.ContactManager.entities.Users;

public interface ContactFormService {

	Contact saveContact(Contact contact);

	Contact updateContact(Contact contact);

	List<Contact> getAll(Contact contact);

	Contact getById(String id);

	Page<Contact> searchByName(String name, int page, int size, String sortBy, String direction,
			String loggedInUserName);

	Page<Contact> searchByEmail(String email, int page, int size, String sortBy, String direction,
			String loggedInUserName);

	Page<Contact> searchByPhoneNo(String phoneNo, int page, int size, String sortBy, String direction,
			String loggedInUserName);

	void delete(String id) throws Throwable;

	List<Contact> getByUserId(String userId);


	Page<Contact> getByUser(Users users, int page, int size, String sort, String direction);

	
	
	
	long countByUser(Users user);

	long countFavoritesByUser(Users user);
}

package com.cm.ContactManager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cm.ContactManager.entities.Contact;
import com.cm.ContactManager.services.ContactFormService;

 
@RestController
@RequestMapping("/api")
public class ApiController {

	@Autowired
	private ContactFormService service;
	
	@GetMapping("/contact/{contactID}")
	public Contact getContact(@PathVariable String contactID) {
		try {
			return service.getById(contactID);
		} catch (Throwable e) {
			// This catches the error and lets Spring Boot handle it automatically
			throw new RuntimeException("Contact not found with ID: " + contactID);
		}
	}
}
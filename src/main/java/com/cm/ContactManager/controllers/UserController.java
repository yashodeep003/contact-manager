package com.cm.ContactManager.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.helpers.Helper;
import com.cm.ContactManager.services.UserServicesInterface;

@Controller
@RequestMapping("/user")
public class UserController {
	
	private Logger logger = LoggerFactory.getLogger(UserController.class); 	
	
	@Autowired
	private UserServicesInterface userservice;
	 
	
	
	//user dashboard page
	@RequestMapping("/dashboard")
	public String userDashbaord() {
		
		return "user/dashboard";
		
	}
	
	private String getClass(Class<UserController> class1) {
		
		return null;
	}

	//user profile
	@RequestMapping("/profile")
	public String userProfile(Model model, Authentication authentication) {
		
		
		
		return "user/profile";
	}
	
	
	//add contact page
	
	//view contact
	
	//edit contact
	
	//delete contact
	
	//search contact
	

}

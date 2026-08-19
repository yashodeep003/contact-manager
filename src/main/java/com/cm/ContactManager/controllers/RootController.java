package com.cm.ContactManager.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.helpers.Helper;
import com.cm.ContactManager.services.UserServicesInterface;

@ControllerAdvice
public class RootController {

	private Logger logger = LoggerFactory.getLogger(UserController.class); 	
	
	@Autowired
	private UserServicesInterface userservice;
	
	@ModelAttribute
	public void addLoggedInUserInfo(Model model,Authentication authentication)
	{
		if(authentication==null) {
			return;
		}
		
		System.out.println("== Adding logged in user info to Model ==");
		String username = Helper.getEmailOfLoggedInUser(authentication);
		logger.info("User logged in is == "+ username);
		
		
		Users user= userservice.getByEmail(username);
		System.out.println(user.toString());
		
		if(user==null) {
			model.addAttribute("loggedInUser",null);
			
		}
		else {
			System.out.println(user.getName());
			System.out.println(user.getEmail());
			
			
			model.addAttribute("loggedInUser",user);
		}
		
	}
	
}

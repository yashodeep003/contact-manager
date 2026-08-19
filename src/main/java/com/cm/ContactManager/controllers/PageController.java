package com.cm.ContactManager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.forms.UserForm;
import com.cm.ContactManager.helpers.Message;
import com.cm.ContactManager.helpers.MsgType;
import com.cm.ContactManager.servicesImpl.UserImpl;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {

	@Autowired
	UserImpl userimpl;

	@GetMapping("/")
	public String base(Model model) {
		System.out.println("base...");

		return "home";
	}

	@RequestMapping("/home")
	public String home(Model model) {
		System.out.println("Home...");
		model.addAttribute("name", "yashhh");
		return "home";
	}

	@RequestMapping("/about")
	public String about(Model model) {
		System.out.println("about...");

		return "about";

	}

	@RequestMapping("/contact")
	public String contact(Model model) {
		System.out.println("contact...");

		return "contact";

	}

	@RequestMapping("/services")
	public String services(Model model) {
		System.out.println("services...");

		return "services";
	}

	@RequestMapping("/signup")
	public String signup(Model model) {
		System.out.println("signup...");

		UserForm userForm = new UserForm();

		model.addAttribute("userForm", userForm);

		return "signup";
	}

	//signin page
	@RequestMapping("/signin")
	public String login(Model model) {
		System.out.println("signin...");

		return "signin";
	}

	
	// register process
	@RequestMapping(value = "/do_register", method = RequestMethod.POST)
	public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult , HttpSession session) {

		System.out.println("processing Register ");
		System.out.println(userForm);

		//validate from data
		if(rBindingResult.hasErrors()) {
			return "signup";
		}
		
		// Create user using regular constructor
		Users user = new Users();
		user.setName(userForm.getName());
		user.setEmail(userForm.getEmail());
		user.setPassword(userForm.getPassword());
		user.setPhoneNo(userForm.getPhone());
		user.setAbout("Hi! I'm using Contact Manager");
		user.setProfilePic("https://www.pngall.com/profile-png/download/51600/");

		System.out.println("User created: " + user);

		// Save to database
		Users u = userimpl.saveUser(user);
		System.out.println("user saved .." + u);

		Message message = Message.builder()
		        .content("Welcome! Your registration was successful. Let’s get started.")
		        .type(MsgType.green)
		        .build();

		 session.setAttribute("msg", message);

		return "redirect:/signin";
	}
	
	
	
	@RequestMapping("/signinerror")
	public String signinerror(Model model) {
		System.out.println("signinerror...");

		return "errorsignin";
	}
	
	
	@RequestMapping("/search")
	public String search(Model model) {

		return "user/search";
	}
	

}

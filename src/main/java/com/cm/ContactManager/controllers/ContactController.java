package com.cm.ContactManager.controllers;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cm.ContactManager.entities.Contact;
import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.forms.ContactForm;
import com.cm.ContactManager.helpers.Helper;
import com.cm.ContactManager.helpers.Message;
import com.cm.ContactManager.helpers.MsgType;
import com.cm.ContactManager.services.ContactFormService;
import com.cm.ContactManager.services.ImageService;
import com.cm.ContactManager.services.UserServicesInterface;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/user/contacts")
public class ContactController {

	@Autowired
	private ContactFormService contactFormService;

	@Autowired
	private UserServicesInterface userservicesInterface;

	@Autowired
	private ImageService imageService;

	private Logger logger = org.slf4j.LoggerFactory.getLogger(ContactController.class);

	@RequestMapping("/add")
	public String addContactView(Model model) {

		ContactForm contactForm = new ContactForm();

//		contactForm.setName("Yashodeep");
//		contactForm.setFav(true);
//		contactForm.setEmail("yash@gmail.com");

		model.addAttribute("contactForm", contactForm);
		return "user/add_contact";
	}

	@RequestMapping(value = "add", method = RequestMethod.POST)
	public String saveContact(
			@Valid @ModelAttribute ContactForm contactForm, 
			BindingResult bindingResult,
			Authentication authentication, 
			HttpSession httpSession, 
			RedirectAttributes redirectAttributes ,
			Model model) {

		// process form data

		// validate form before saving it like we done in user
		if (bindingResult.hasErrors()) {
			return "user/add_contact";
		}

		String username = Helper.getEmailOfLoggedInUser(authentication);

		Users users = userservicesInterface.getByEmail(username);

		System.out.println(contactForm);

		// getting file name
		logger.info("File Info..{}", contactForm.getPic().getOriginalFilename());

		String fileURL = imageService.uploadimg(contactForm.getPic());

		Contact contact = new Contact();

		contact.setName(contactForm.getName());
		contact.setEmail(contactForm.getEmail());
		contact.setPhoneNo(contactForm.getPhoneNo());
		contact.setAddress(contactForm.getAddress());
		contact.setPic(fileURL);
		contact.setDescription(contactForm.getDescription());
		contact.setFav(contactForm.isFav());
		contact.setWebLink(contactForm.getWebLink());
		contact.setLinkedInLink(contactForm.getLinkedInLink());
		contact.setUsers(users);

		contactFormService.saveContact(contact);

		Message message = Message.builder().content("Contact Saved.").type(MsgType.green).build();

		httpSession.setAttribute("msg", message);
		
		
		/* model.addAttribute("contact", contact); */
		

		return "redirect:/user/contacts/add";

	}

	// view contact
	@RequestMapping("contact_list")
	public String viewContact(
			@RequestParam(value =  "size", defaultValue = "10") int size, 
			@RequestParam(value = "page" , defaultValue = "0") int page,
			@RequestParam(value = "sortBy", defaultValue = "name") String sortBy, 
			@RequestParam(value = "direction" ,defaultValue = "asc") String direction, 
			Model model,
			Authentication authentication) {
		
		// Validate parameters
	    if (size < 1) {
	        size = 10;
	    }
	    if (page < 0) {
	        page = 0;
	    }

		String userName = Helper.getEmailOfLoggedInUser(authentication);

		Users users = userservicesInterface.getByEmail(userName);

		Page<Contact> pageContact = contactFormService.getByUser(users, page, size, sortBy, direction);

		model.addAttribute("pageContact", pageContact);

		return "user/contacts";

	}
	
	
	
	@RequestMapping("/search")
	public String searchHandler(@RequestParam("field") String field ,
								@RequestParam("keyword") String keyword,
								@RequestParam(value = "size" , defaultValue = "10") int size,
								@RequestParam(value = "page" , defaultValue = "0") int page,
								@RequestParam(value = "sortBy", defaultValue = "name") String sortBy, 
								@RequestParam(value = "direction" ,defaultValue = "asc") String direction,
								Model model ,
								@RequestParam("action") String loggedInUserName) {
		
		Page<Contact> pageContact=null;
		
 
//		System.out.println("=================" + loggedInUserName);
//		System.out.println("==================================================");
//		System.out.println("fiels is --- "+ field +" " + " Keyword id ---- "+keyword);
//		System.out.println("==================================================");
		
		if(field.equalsIgnoreCase("name")) {
			pageContact =contactFormService.searchByName(keyword, page, size, sortBy, direction,loggedInUserName);
		}
		else if (field.equalsIgnoreCase("email")) {
			pageContact = contactFormService.searchByEmail(keyword, page, size, sortBy, direction,loggedInUserName);
			
		}
		else if (field.equalsIgnoreCase("phoneNo")) {
			pageContact = contactFormService.searchByPhoneNo(keyword, page, size, sortBy, direction,loggedInUserName);
					
		}
		
		model.addAttribute("pageContact",pageContact);
		  
		return "user/search";
	}
	
	
	@RequestMapping("/delete/{contactID}")
	public String deleteContact(@PathVariable String contactID) throws Throwable {
		
		System.out.println(contactID);
		contactFormService.delete(contactID);
		System.out.println("===========Contact Deleted " + contactID + "=============");
		
		return "redirect:/user/contacts/contact_list";
	}
	
	
	@RequestMapping("/view/{contactID}")
	public String updateContact(@PathVariable String contactID , Model model) throws Throwable {
		
		var contact = contactFormService.getById(contactID);
		
		ContactForm contactForm =  new ContactForm();
		
		contactForm.setName(contact.getName());
		contactForm.setEmail(contact.getEmail());
		contactForm.setPhoneNo(contact.getPhoneNo());
		contactForm.setPicUrl(contact.getPic());
		contactForm.setAddress(contact.getAddress());
		contactForm.setDescription(contact.getDescription());
		contactForm.setLinkedInLink(contact.getLinkedInLink());
		contactForm.setWebLink(contact.getWebLink());
		
		model.addAttribute("contactForm", contactForm);
		model.addAttribute("contactid" , contactID);
		
		
		
		return "user/update_contact_view";
	}

	
	
	@RequestMapping(value = "/update/{contactID}", method = RequestMethod.POST)
	public String update(
	        @PathVariable("contactID") String contactID, 
	        @Valid @ModelAttribute ContactForm contactForm, 
	        BindingResult bindingResult, 
	        HttpSession httpSession,
	        Model model) {
	    
	    // 1. Catch validation errors and return the user to the form
	    if (bindingResult.hasErrors()) {
	        model.addAttribute("contactid", contactID); // Required for the form action URL to work
	        return "user/update_contact_view";
	    }

	    Contact con = new Contact();
	    con.setContactID(contactID);
	    con.setEmail(contactForm.getEmail());
	    con.setName(contactForm.getName());
	    con.setPhoneNo(contactForm.getPhoneNo());
	    con.setAddress(contactForm.getAddress());
	    con.setDescription(contactForm.getDescription());
	    con.setLinkedInLink(contactForm.getLinkedInLink());
	    con.setWebLink(contactForm.getWebLink());
	    con.setFav(contactForm.isFav());
	    
	    // 2. Handle image upload if a new file is selected
	    if (contactForm.getPic() != null && !contactForm.getPic().isEmpty()) {
	        String fileURL = imageService.uploadimg(contactForm.getPic());
	        con.setPic(fileURL);
	    } else {
	        // Keep the old picture URL if no new image is uploaded (requires hidden input in HTML)
	        con.setPic(contactForm.getPicUrl());
	    }

	    contactFormService.updateContact(con);

	    System.out.println("\nContact Updated\n");

	    // 3. Use HttpSession for flash messages during a redirect
	    Message message = Message.builder().content("Contact Updated").type(MsgType.green).build();
	    httpSession.setAttribute("msg", message);

	    // 4. Fixed the redirect URL typo ("contacts" instead of "contact")
	    return "redirect:/user/contacts/view/" + contactID;
	}
	
	
	
	
	
	
	
	
	
}

package com.cm.ContactManager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.helpers.Helper;
import com.cm.ContactManager.services.ContactFormService;
import com.cm.ContactManager.services.UserServicesInterface;

@Controller
@RequestMapping("/user")
public class DashboardController {

    @Autowired
    private UserServicesInterface userservicesInterface;

    @Autowired
    private ContactFormService contactFormService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        
        // 1. Get the currently logged-in user's email
        String username = Helper.getEmailOfLoggedInUser(authentication);
        
        // 2. Fetch the user object from the database
        Users user = userservicesInterface.getByEmail(username);

        // 3. Fetch real metrics from the database using our new service methods
        long totalContacts = contactFormService.countByUser(user);
        long favoriteContactsCount = contactFormService.countFavoritesByUser(user);
        
        // 4. Send the data to the Thymeleaf template
        model.addAttribute("totalContacts", totalContacts);
        model.addAttribute("favoriteContactsCount", favoriteContactsCount);
        model.addAttribute("loggedInUser", user);

        return "user/dashboard";
    }
}
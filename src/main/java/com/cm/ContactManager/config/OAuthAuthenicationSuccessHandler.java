package com.cm.ContactManager.config;

import java.io.IOException;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.cm.ContactManager.entities.Provides;
import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.repo.UserRepo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuthAuthenicationSuccessHandler implements AuthenticationSuccessHandler{

	Logger logger = LoggerFactory.getLogger(OAuthAuthenicationSuccessHandler.class);
	
	@Autowired
	private UserRepo userrepo;
	
	
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		 
		logger.info("OAuthAuthenicationSuccessHandler");
		
		DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();
		
		logger.info(user.getName());
		
		user.getAttributes().forEach((key, value) -> {
			
			logger.info(" {} => {}",key,value);
		});
		
		
		String name = user.getAttribute("name");
		String email = user.getAttribute("email");
		String picture = user.getAttribute("picture");
		
		
		//create user and save to db
		
		Users user1 = new Users();
		user1.setName(name);
		user1.setEmail(email);
		user1.setPassword("demo");
		user1.setProfilePic(picture);
		user1.setUserID(UUID.randomUUID().toString());
		user1.setProvides(Provides.GOOGLE);
		user1.setEmailVarified(true);
		user1.setEnable(true);
		user1.setAbout("This Account Created by GOOGLE...!");
	
		
		//userrepo.save(user1);
		
		Users user2=  userrepo.findByEmail(email);
		
		if(user2==null) {
			userrepo.save(user1);
			logger.info("User Saved to DB..  "+email);
		}
		
		response.sendRedirect("/user/profile");
		
	}

	
	
}

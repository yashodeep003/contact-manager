package com.cm.ContactManager.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.exceptions.ResourceNotFoundException;
import com.cm.ContactManager.repo.UserRepo;
import com.cm.ContactManager.services.UserServicesInterface;

@Service
public class UserImpl implements UserServicesInterface {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public Users saveUser(Users user) {
		//userId Have to generate
		String userID = UUID.randomUUID().toString();

		user.setUserID(userID);
		
		user.setPassword(passwordEncoder.encode(user.getPassword()) );
		
		return userRepo.save(user);
	}

	@Override
	public Optional<Users> getUserById(String id) {

		return userRepo.findById(id);

	}

	@Override
	public Optional<Users> updateUser(Users users) {

		Users users2 = userRepo.findById(users.getUserID())
				.orElseThrow();
		// update user2 from user

		users2.setName(users.getName());
		users2.setEmail(users.getEmail());
		users2.setPassword(users.getPassword());
		users2.setAbout(users.getAbout());
		users2.setPhoneNo(users.getPhoneNo());
		users2.setProfilePic(users.getProfilePic());
		users2.setEnable(users.isEnable());
		users2.setEmailVarified(users.isEmailVarified());
		users2.setPhoneVarified(users.isPhoneVarified());
		users2.setProvides(users.getProvides());
		users2.setProviderUserID(users.getProviderUserID());

		// save user to DB

		Users u = userRepo.save(users2);

		return Optional.ofNullable(u);

	}

	@Override
	public void deleteUser(String id) {

		Users users2 = userRepo.findById(id).orElseThrow();

		userRepo.delete(users2);

	}

	@Override
	public boolean isUserExist(String id) {

		Users users2 = userRepo.findById(id).orElse(null);

		return users2 != null ? true : false;
	}

	@Override
	public List<Users> getAllUsers() {

		return userRepo.findAll();
	}

	@Override
	public Users getByEmail(String email) {
		
		
		return userRepo.findByEmail(email);
	}

}

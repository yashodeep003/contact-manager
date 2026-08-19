package com.cm.ContactManager.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cm.ContactManager.entities.Contact;
import com.cm.ContactManager.entities.Users;
import com.cm.ContactManager.exceptions.ResourceNotFoundException;
import com.cm.ContactManager.repo.ContactFormRepo;
import com.cm.ContactManager.services.ContactFormService;


@Service
public class ContactFormServiceImp implements ContactFormService{

	@Autowired
	private ContactFormRepo ContactFormRepo;
	
	
	
	@Override
	public Contact saveContact(Contact contact) {
 
		String contactID = UUID.randomUUID().toString();
		contact.setContactID(contactID);
		
		return (Contact) ContactFormRepo.save(contact);
	}

	@Override
	public Contact updateContact(Contact contact) {
		 
		Contact contactOld = ContactFormRepo.findById(contact.getContactID())
	            .orElseThrow(() -> new ResourceNotFoundException("Contact not found with given ID"));
		
		contactOld.setName(contact.getName());
		contactOld.setEmail(contact.getEmail());
		contactOld.setName(contact.getName());
		contactOld.setPhoneNo(contact.getPhoneNo());
		contactOld.setAddress(contact.getAddress());
		contactOld.setDescription(contact.getDescription());
		contactOld.setLinkedInLink(contact.getLinkedInLink());
		contactOld.setWebLink(contact.getWebLink());
		contactOld.setFav(contact.isFav());
		contactOld.setPic(contact.getPic());
		 
		
		
		
		return ContactFormRepo.save(contactOld);
		
		
	}

	@Override
	public List<Contact> getAll(Contact contact) {
		 
		return ContactFormRepo.findAll();
	}

	@Override
	public Contact getById(String id) {
	    return ContactFormRepo.findById(id).orElseThrow(
	        () -> new RuntimeException("Contact not found")
	    );
	}

	@Override
	@Transactional
	public void delete(String id) throws Throwable {
		 
		var contact1 =  ContactFormRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Contact not found with given ID"));
		System.out.println(contact1+"In contact service******************");
	 
	  //ContactFormRepo.delete(contact1);
	  ContactFormRepo.deleteContactWithId(id);
	}

 

	@Override
	public List<Contact> getByUserId(String userId) {
		
		return ContactFormRepo.findByUserId(userId);
	}

	@Override
	public Page<Contact> getByUser(Users users , int page ,int size , String sortBy , String direction) {
		
		// Validate page and size parameters
	    if (page < 0) {
	        page = 0;
	    }
	    if (size < 1) {
	        size = 1; // or some default value like 10
	    }
		
		
		Sort sort= direction.equals("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		
		var pageable = PageRequest.of(page, size, sort);

		return ContactFormRepo.findByUsers(users , pageable);
	}

	@Override
	public Page<Contact> searchByName(String name ,int page , int size , String sortBy , String direction,String loggedInUserName) {
		
		
		Sort sort = direction.equals("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		var pageable = PageRequest.of(page ,size,sort);
		
		
		//return ContactFormRepo.findByNameContaining(name, pageable);
		//return ContactFormRepo.findByUsers_NameAndNameLike(name, loggedInUserName, pageable);
		
		return ContactFormRepo.findByNameContaining(loggedInUserName, name, pageable);
	}

	@Override
	public Page<Contact> searchByEmail(String email ,int page , int size , String sortBy , String direction , String loggedInUserName) {
		
		Sort sort = direction.equals("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		var pageable = PageRequest.of(page ,size,sort);
		
		
		
		return ContactFormRepo.findExactByEmail(loggedInUserName,email,pageable);
	}

	@Override
	public Page<Contact> searchByPhoneNo(String phoneNo ,int page , int size , String sortBy , String direction , String loggedInUserName) {
		  
		Sort sort = direction.equals("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		var pageable = PageRequest.of(page ,size,sort);
		
		
		return ContactFormRepo.findExactByPhoneNo(loggedInUserName,phoneNo, pageable);
	}

	@Override
	public long countByUser(Users user) {

		return ContactFormRepo.countByUsers(user);
	}

	@Override
	public long countFavoritesByUser(Users user) {
		return ContactFormRepo.countByUsersAndFavTrue(user);
	}

}

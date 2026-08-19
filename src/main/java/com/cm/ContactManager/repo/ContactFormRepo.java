package com.cm.ContactManager.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cm.ContactManager.entities.Contact;
import com.cm.ContactManager.entities.Users;

@Repository
@EnableJpaRepositories
public interface ContactFormRepo extends JpaRepository<Contact, String> {

	@Query("SELECT c FROM contact c WHERE c.users.userID = :userId")
	List<Contact> findByUserId(@Param("userId") String userId);

	Page<Contact> findByUsers(Users users, Pageable pageable);

//    Page<Contact> findByNameContaining(String name , Pageable pageable);
//    
//    Page<Contact> findByEmailContaining(String email , Pageable pageable);
//    
//    Page<Contact> findByPhoneNoContaining(String phoneNo , Pageable pageable); 

	// Page<Contact> findByUsers_NameAndNameLike(String userName, String
	// namePattern, Pageable pageable);

	// ✅ EXACT MATCH - Name equals 'rock'
	@Query("SELECT c FROM contact c WHERE c.users.name = :userName AND c.name LIKE CONCAT('%', :name, '%')")
	Page<Contact> findByNameContaining(@Param("userName") String loggedInUserName, @Param("name") String name,
			Pageable pageable);

	@Query("SELECT c FROM contact c WHERE c.users.name = :userName AND c.email = :email")
	Page<Contact> findExactByEmail(@Param("userName") String userName, @Param("email") String email, Pageable pageable);

	@Query("SELECT c FROM contact c WHERE c.users.name = :userName AND c.phoneNo = :phoneNo")
	Page<Contact> findExactByPhoneNo(@Param("userName") String loggedInUserName, @Param("phoneNo") String phoneNo,
			Pageable pageable);

	@Modifying
	@Transactional
	@Query("DELETE FROM contact c WHERE c.contactID = :contactID")
	void deleteContactWithId(@Param("contactID") String contactID);

	
	
	
	// Automatically counts total contacts for a specific user
	long countByUsers(Users user);

	// Automatically counts contacts for a specific user where fav = true
	long countByUsersAndFavTrue(Users user);
}
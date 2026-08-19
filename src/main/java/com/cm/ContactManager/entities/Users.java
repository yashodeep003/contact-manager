package com.cm.ContactManager.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Builder;


@Entity(name = "users")
@Builder 
public class Users implements UserDetails{

	@Id
	private String userID;

	@Column(name = "user_name", nullable = false)
	private String name;

	@Column(unique = true, nullable = false)
	private String email;

	@Column(nullable = false)
	private String password;


	@Column(nullable = true) 
	private String about;

	private String profilePic;

	@Column(name = "phone_number", nullable = false)
	private String phoneNo;

	private boolean enable = true;
	private boolean emailVarified = false;
	private boolean phoneVarified = false;

	
	// Self , Google
	@Enumerated(value= EnumType.STRING)
	private Provides provides=Provides.SELF;
	private String providerUserID;

	@OneToMany(mappedBy = "users", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Contact> contact = new ArrayList<>();

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public String getProfilePic() {
		return profilePic;
	}

	public void setProfilePic(String profilePic) {
		this.profilePic = profilePic;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public boolean isEnable() {
		return enable;
	}

	public void setEnable(boolean enable) {
		this.enable = enable;
	}

	public boolean isEmailVarified() {
		return emailVarified;
	}

	public void setEmailVarified(boolean emailVarified) {
		this.emailVarified = emailVarified;
	}

	public boolean isPhoneVarified() {
		return phoneVarified;
	}

	public void setPhoneVarified(boolean phoneVarified) {
		this.phoneVarified = phoneVarified;
	}

	public Provides getProvides() {
		return provides;
	}

	public void setProvides(Provides provides) {
		this.provides = provides;
	}

	public String getProviderUserID() {
		return providerUserID;
	}

	public void setProviderUserID(String providerUserID) {
		this.providerUserID = providerUserID;
	}

	public List<Contact> getContact() {
		return contact;
	}

	public void setContact(List<Contact> contact) {
		this.contact = contact;
	}

	public Users(String userID, String name, String email, String password, String about, String profilePic,
			String phoneNo, boolean enable, boolean emailVarified, boolean phoneVarified, Provides provides,
			String providerUserID, List<Contact> contact) {
		super();
		this.userID = userID;
		this.name = name;
		this.email = email;
		this.password = password;
		this.about = about;
		this.profilePic = profilePic;
		this.phoneNo = phoneNo;
		this.enable = enable;
		this.emailVarified = emailVarified;
		this.phoneVarified = phoneVarified;
		this.provides = provides;
		this.providerUserID = providerUserID;
		this.contact = contact;
	}

	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int hashCode() {
		return Objects.hash(about, contact, email, emailVarified, enable, name, password, phoneNo, phoneVarified,
				profilePic, providerUserID, provides, userID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Users other = (Users) obj;
		return Objects.equals(about, other.about) && Objects.equals(contact, other.contact)
				&& Objects.equals(email, other.email) && emailVarified == other.emailVarified && enable == other.enable
				&& Objects.equals(name, other.name) && Objects.equals(password, other.password)
				&& Objects.equals(phoneNo, other.phoneNo) && phoneVarified == other.phoneVarified
				&& Objects.equals(profilePic, other.profilePic) && Objects.equals(providerUserID, other.providerUserID)
				&& provides == other.provides && Objects.equals(userID, other.userID);
	}

	@Override
	public String toString() {
		return "Users [userID=" + userID + ", name=" + name + ", email=" + email + ", password=" + password + ", about="
				+ about + ", profilePic=" + profilePic + ", phoneNo=" + phoneNo + ", enable=" + enable
				+ ", emailVarified=" + emailVarified + ", phoneVarified=" + phoneVarified + ", provides=" + provides
				+ ", providerUserID=" + providerUserID + ", contact=" + contact + "]";
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	 
		return null;
	}

	@Override
	public String getUsername() {
		 
		return this.email;
	}
	
	

	   @Override
	   public boolean isAccountNonExpired() {

		return true;
	   }

	   @Override
	   public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	   }

	   @Override
	   public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	   }

	   @Override
	   public boolean isEnabled() {

		return this.enable;
	   }

}

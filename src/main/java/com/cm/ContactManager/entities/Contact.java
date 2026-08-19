package com.cm.ContactManager.entities;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity(name = "contact")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Contact {

	
	@Id
	@Column(name = "ID")
	private String contactID;
	private String name;
	private String email;
	private String phoneNo;
	private String address;
	private String pic;
	private String description;
	private boolean fav=false;
	private String webLink;
	private String linkedInLink;
	
 
	
	@ManyToOne
	@JsonIgnore
	private Users users;
	
	@OneToMany(mappedBy = "contact", cascade = CascadeType.ALL)
	@JsonIgnore 
	private List<SocialLink> socialLink = new ArrayList<SocialLink>();

	public String getContactID() {
		return contactID;
	}

	public void setContactID(String contactID) {
		this.contactID = contactID;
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String fileURL) {
		this.pic = fileURL;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isFav() {
		return fav;
	}

	public void setFav(boolean fav) {
		this.fav = fav;
	}

	public String getWebLink() {
		return webLink;
	}

	public void setWebLink(String webLink) {
		this.webLink = webLink;
	}

	public String getLinkedInLink() {
		return linkedInLink;
	}

	public void setLinkedInLink(String linkedInLink) {
		this.linkedInLink = linkedInLink;
	}

	public Users getUsers() {
		return users;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

	public List<SocialLink> getSocialLink() {
		return socialLink;
	}

	public void setSocialLink(List<SocialLink> socialLink) {
		this.socialLink = socialLink;
	}

	
	
	
	
	
	
}

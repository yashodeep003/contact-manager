package com.cm.ContactManager.forms;

import java.util.Objects;

import org.springframework.web.multipart.MultipartFile;

import com.cm.ContactManager.validators.ValidFile;

import jakarta.validation.constraints.NotBlank;

public class ContactForm {

	@NotBlank(message = "Name is Requried.")
	private String name;

	@NotBlank(message = "Email is Requried.")
	private String email;

	@NotBlank(message = "Phone No is Requried.")
	private String phoneNo;

	private String address;

	@ValidFile
	private MultipartFile pic;

	private String description;

	private String webLink;

	private String linkedInLink;

	private boolean fav;

	private String picUrl;
	
	
	
	
	
	
	
	
	
	
	
	public String getPicUrl() {
		return picUrl;
	}

	public void setPicUrl(String picUrl) {
		this.picUrl = picUrl;
	}

	public ContactForm(@NotBlank(message = "Name is Requried.") String name,
			@NotBlank(message = "Email is Requried.") String email,
			@NotBlank(message = "Phone No is Requried.") String phoneNo, String address, MultipartFile pic, String description,
			String webLink, String linkedInLink, boolean fav,String picUrl) {
		super();
		this.name = name;
		this.email = email;
		this.phoneNo = phoneNo;
		this.address = address;
		this.pic = pic;
		this.description = description;
		this.webLink = webLink;
		this.linkedInLink = linkedInLink;
		this.fav = fav;
		this.picUrl=picUrl;
	}

	public ContactForm() {
		super();
		// TODO Auto-generated constructor stub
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

	public MultipartFile getPic() {
		return pic;
	}

	public void setPic(MultipartFile pic) {
		this.pic = pic;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	
	
	
	

	public boolean isFav() {
		return fav;
	}

	public void setFav(boolean fav) {
		this.fav = fav;
	}

	@Override
	public int hashCode() {
		return Objects.hash(address, description, email, fav, linkedInLink, name, phoneNo, pic, webLink);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContactForm other = (ContactForm) obj;
		return Objects.equals(address, other.address) && Objects.equals(description, other.description)
				&& Objects.equals(email, other.email) && fav == other.fav
				&& Objects.equals(linkedInLink, other.linkedInLink) && Objects.equals(name, other.name)
				&& Objects.equals(phoneNo, other.phoneNo) && Objects.equals(pic, other.pic)
				&& Objects.equals(webLink, other.webLink);
	}

	@Override
	public String toString() {
		return "ContactForm [name=" + name + ", email=" + email + ", phoneNo=" + phoneNo + ", address=" + address
				+ ", pic=" + pic + ", description=" + description + ", webLink=" + webLink + ", linkedInLink="
				+ linkedInLink + ", fav=" + fav + "]";
	}

}

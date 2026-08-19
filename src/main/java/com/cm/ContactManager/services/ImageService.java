package com.cm.ContactManager.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

	public String uploadimg(MultipartFile multipartFile);
	
	public String getURlFromPublicID(String public_id);
	
	
}

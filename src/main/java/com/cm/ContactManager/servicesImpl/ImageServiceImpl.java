package com.cm.ContactManager.servicesImpl;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.cm.ContactManager.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService{

 
	private Cloudinary cloudinary;
 
 

	public ImageServiceImpl(Cloudinary cloudinary) {
		super();
		this.cloudinary = cloudinary;
	}

 

	@Override
	public String uploadimg(MultipartFile pic) {
	  
		//upload img to cloud or server
		
		String fileName = UUID.randomUUID().toString();
		
		
		
		
		try {
			byte[] data = new byte[pic.getInputStream().available()];
			
			pic.getInputStream().read(data);
			cloudinary.uploader().upload(data,ObjectUtils.asMap(
					
					"public_id",fileName ));
			
			return this.getURlFromPublicID(fileName);
		} catch (IOException e) {
			
			e.printStackTrace();
			
			return null;
		}
		
		
		
	}



	@Override
	public String getURlFromPublicID(String public_id) {
	 
		
		return cloudinary
				.url()
				.transformation(
						new Transformation<>()
						.width(500)
						.height(500)
						.crop("fill"))
				.generate(public_id);
	}

 

	
}

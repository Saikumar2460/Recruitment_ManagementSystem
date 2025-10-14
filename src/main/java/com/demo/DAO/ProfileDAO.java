package com.demo.DAO;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;
import com.demo.controller.ProfileController;
import com.demo.entity.Profile;
import com.demo.repository.ProfileRepository;

@Repository
public class ProfileDAO
{
	@Autowired
	ProfileRepository profileRepository;

	public Profile createProfile(Profile profile)
	{
		return profileRepository.save(profile);
	}
	public String uploadResume(int id,MultipartFile file) throws IOException
	{
		Optional<Profile> profile = profileRepository.findById(id);
		Profile profile1;
		if(profile.isEmpty())
		{
			throw new RuntimeException("Profile not found with id: " + 10);
		}
		else
		{
			profile1 = profile.get();
		}
	            
		String uploadDr = "uploads/";
		Files.createDirectories(Paths.get(uploadDr));
		String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
		Path filePath = Paths.get(uploadDr, fileName);
		Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
		profile1.setResumeFileLink(filePath.toString());
	    profileRepository.save(profile1);
	    return "Resume uploaded successfully at: " + filePath.toString();
	}
}

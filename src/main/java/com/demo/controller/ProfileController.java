package com.demo.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.demo.entity.Profile;
import com.demo.service.ProfileService;

@RestController
public class ProfileController
{
	@Autowired
	ProfileService profileService;
	
	@PostMapping("/profile")
	public Profile createProfile(@RequestBody Profile profile)
	{
		return profileService.createProfile(profile);
	}
	@PostMapping("/profile/{id}/uploadResume")
	public String uploadResume(@PathVariable int id, @RequestParam("file") MultipartFile file) throws IOException
	{
		return profileService.uploadResume(id, file);
	}
}

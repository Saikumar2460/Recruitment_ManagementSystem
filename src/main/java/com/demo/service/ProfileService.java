package com.demo.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.demo.DAO.ProfileDAO;
import com.demo.entity.Profile;

@Service
public class ProfileService
{
	@Autowired
	ProfileDAO profileDAO;
	public Profile createProfile(Profile profile)
	{
		return profileDAO.createProfile(profile);
	}
	public String uploadResume(int id,MultipartFile file)throws IOException
	{
		return profileDAO.uploadResume(id, file);
	}
}

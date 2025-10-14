package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.DAO.AuthDAO;
import com.demo.entity.User;

@Service
public class AuthService
{
	@Autowired
	AuthDAO authDAO;
	public User userRegistration(User user) 
	{
		return authDAO.userRegistration(user);
	}
	public User userLogin(String emailid,String password)
	{
		return authDAO.userLogin(emailid, password);
	}
}

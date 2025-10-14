package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.User;
import com.demo.service.AuthService;

@RestController
public class AuthController 
{
	@Autowired
	AuthService authService;
	
	@PostMapping("/signUp")
	public User userRegistration(@RequestBody User user)
	{
		return authService.userRegistration(user);
	}
	
	@PostMapping("/Login/{emailid}/{password}")
	public String userLogin(@PathVariable String emailid, @PathVariable String password)
	{
		User user =  authService.userLogin(emailid, password);
		if(user != null)
		{
			return "Login Sucessfully...";
		}
		else
		{
			return "Incorrect EmailId and Password...";
		}
	}
}

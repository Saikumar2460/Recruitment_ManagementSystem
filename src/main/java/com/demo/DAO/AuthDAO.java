package com.demo.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.demo.entity.User;
import com.demo.repository.UserRepository;

@Repository
public class AuthDAO 
{
	@Autowired
	UserRepository userRepository;
	public User userRegistration(User user)
	{
		return userRepository.save(user);
	}
	public User userLogin(String emailid,String password)
	{
		return userRepository.findByEmailIdAndPasswordHash(emailid, password);
	}
}

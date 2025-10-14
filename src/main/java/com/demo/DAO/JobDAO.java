package com.demo.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.demo.entity.Job;
import com.demo.entity.User;
import com.demo.repository.JobRepository;
import com.demo.repository.UserRepository;

@Repository
public class JobDAO 
{
	@Autowired
	JobRepository jobRepository;
	public Job createJob(Job job)
	{
		return jobRepository.save(job);
	}
	@Autowired
	UserRepository userRepository;
	public User getadminDetails()
	{
		String userType = "admin";
		return userRepository.findByUserType(userType);
	}
	public List<Job> getallJobDetails()
	{
		return jobRepository.findAll();
	}
}

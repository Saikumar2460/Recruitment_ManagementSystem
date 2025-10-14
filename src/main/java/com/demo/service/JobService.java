package com.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.DAO.JobDAO;
import com.demo.entity.Job;
import com.demo.entity.User;
import com.demo.repository.UserRepository;

@Service
public class JobService 
{
	@Autowired
	JobDAO jobDAO;
	
	public Job createJob(Job job)
	{
		job.setPostedOn(LocalDate.now());
		job.setTotalApplications(0);
		User user =jobDAO.getadminDetails();
		job.setPostedBy(user);
		return jobDAO.createJob(job);
	}
	public List<Job> getalljobDetails()
	{
		return jobDAO.getallJobDetails();
	}
	
}

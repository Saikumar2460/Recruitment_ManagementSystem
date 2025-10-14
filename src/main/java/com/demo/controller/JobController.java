package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Job;
import com.demo.service.JobService;

@RestController
public class JobController 
{
	@Autowired
	JobService jobService;
	
	@PostMapping("/admin/job")
	public Job createJob(@RequestBody Job job)
	{
		return jobService.createJob(job);
	}
	@GetMapping("/getAllJobs")
	public List<Job> getAllJobDetails()
	{
		return jobService.getalljobDetails();
	}
}

package com.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity(name = "Job_Details")
public class Job 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int jobId;
	private String title;
	@Column(columnDefinition = "text")
	private String description;
	private LocalDate postedOn;
	private int totalApplications;
	private String companyName;
	
	@ManyToOne
	private User postedBy;
}

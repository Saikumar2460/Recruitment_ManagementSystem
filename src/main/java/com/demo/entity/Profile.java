package com.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "Profile_Details")
public class Profile 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int profileId;
	private String resumeFileLink;
	@Column(columnDefinition = "text")
	private String skills;
	@Column(columnDefinition = "text")
	private String education;
	@Column(columnDefinition = "text")
	private String experience;
	private String name;
	@Column(unique = true)
	private String email;
	private String phone;
	
}

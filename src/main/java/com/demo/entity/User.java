package com.demo.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity(name = "User_Details")
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userID;
	private String name;
	@Column(unique = true)
	private String emailId;
	private String address;
	private String passwordHash;
	private String profileHeadline;
	private String userType; //admin or user
	@OneToOne(cascade = CascadeType.ALL)
	private Profile profile; 
}

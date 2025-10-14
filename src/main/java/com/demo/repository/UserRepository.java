package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>
{
	User findByEmailIdAndPasswordHash(String email,String password);
	User findByUserType(String usertype);
}

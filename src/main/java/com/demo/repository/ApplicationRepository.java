package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Application;
import com.demo.entity.User;

public interface ApplicationRepository extends JpaRepository<Application,Integer>
{

}

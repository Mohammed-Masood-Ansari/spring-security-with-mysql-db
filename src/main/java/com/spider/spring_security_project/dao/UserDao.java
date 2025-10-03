package com.spider.spring_security_project.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

import com.spider.spring_security_project.entity.User;
import com.spider.spring_security_project.repository.UserRepository;

@Repository
public class UserDao {

	@Autowired
	private UserRepository repository;
	
	public User saveUserDao(User user) {
		return repository.save(user);
	}
	
	public User getUserByIdDao(int userId) {
		
		return repository.findById(userId).orElseThrow(()->new UsernameNotFoundException("given user id not found"));
	}
}

package com.spider.spring_security_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spider.spring_security_project.dao.UserDao;
import com.spider.spring_security_project.entity.User;

@RestController
public class UserController {

	@Autowired
	private UserDao userDao;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping(value = "/registerUser")
	public User saveUserController(@RequestBody User user) {

		System.out.println(user);
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		return userDao.saveUserDao(user);
	}
	
	@GetMapping(value = "/getUserById/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public User getUserByIdController(@PathVariable(name = "id") int userId) {
		
		return userDao.getUserByIdDao(userId);
	}

}

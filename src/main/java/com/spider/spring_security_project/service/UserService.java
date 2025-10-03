package com.spider.spring_security_project.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.spider.spring_security_project.entity.User;
import com.spider.spring_security_project.repository.UserRepository;

@Service
public class UserService implements UserDetailsService{

	@Autowired
	private UserRepository userRepository;
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		
		Optional<User> optional=userRepository.findByUsername(username);
	
		if(optional.isPresent()) {
			return new CustomeUser(optional.get()) ;
		}else {
			return null;
		}
	}

}

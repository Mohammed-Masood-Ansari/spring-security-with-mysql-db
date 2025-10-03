package com.spider.spring_security_project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spider.spring_security_project.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByUsername(String username);
}

package com.spider.spring_security_project.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@GetMapping(value = "/getName")
	@PreAuthorize("hasRole('USER')")
	public String getName() {
		return "arun";
	}
	

	@GetMapping(value = "/getSomething")
	@PreAuthorize("hasRole('ADMIN')")
	public String getSomething() {
		return "something went wrong";
	}
}

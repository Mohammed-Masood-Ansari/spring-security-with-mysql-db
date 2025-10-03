package com.spider.spring_security_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spider.spring_security_project.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Integer>{

}

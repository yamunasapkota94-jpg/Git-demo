package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.model.User;

public interface UserRepo extends JpaRepository<User,Integer> {
	

	User findByUnameAndPassword(String urname, String pass);



}

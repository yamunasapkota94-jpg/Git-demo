package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.User;
import com.example.hello.repository.UserRepo;

@Controller

public class LoginController {

	@Autowired
	private UserRepo usrepo;
	@GetMapping("/Login")
	public String getlog() {
		return"Login";
	}
	@PostMapping("/Login")
	public String postlog(@ModelAttribute User user) {
		User U=usrepo.findByUnameAndPassword(user.getUname(), user.getPassword());
		if(U!=null) {
			
			return"Login";
		}
		return"Home";
	}

}

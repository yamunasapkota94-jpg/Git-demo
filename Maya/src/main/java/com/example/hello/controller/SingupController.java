package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.User;
import com.example.hello.repository.UserRepo;

@Controller
public class SingupController {
	@Autowired
	private UserRepo usrepo;
	@GetMapping("/Singup")
	public String getsing() {
		return"Singup";
	}
	@PostMapping("/Singup")
	public String postsing(@ModelAttribute User user) {
		usrepo.save(user);
		return"Singup";
	}

}

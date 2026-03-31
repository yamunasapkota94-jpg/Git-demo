package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.Specialization;
import com.example.hello.repository.SpecializationRepo;

@Controller
public class SpecializationController {
	@Autowired
	private SpecializationRepo szrepo;
	@GetMapping("/Specialization")
	public String getspe() {
		return"Specialization";
	}
	@PostMapping("Specialization")
	public String postspl(@ModelAttribute Specialization specialization) {
		szrepo.save(specialization);
		return"Specialization";
	}

	@GetMapping("/SpecializationList")
	public String getpl(Model model) {
		model.addAttribute("spzlist", szrepo.findAll());
		return"SpecializationList";
	}
}

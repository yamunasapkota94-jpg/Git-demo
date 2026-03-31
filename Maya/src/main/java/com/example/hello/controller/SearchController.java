package com.example.hello.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.Doctor;
import com.example.hello.model.Specialization;
import com.example.hello.repository.AppointmentRepo;
import com.example.hello.repository.DoctorRepo;
import com.example.hello.repository.SpecializationRepo;

@Controller
public class SearchController {
	@Autowired
	private AppointmentRepo arepo;
	@Autowired
	private SpecializationRepo szrepo;
@Autowired
private DoctorRepo drepo;

@GetMapping("/Search")
private String search(Model model) {
	model.addAttribute("spelist", szrepo.findAll());
	return"Search";
}
@PostMapping("/Search")
private String ser(@ModelAttribute Specialization sp,Model model) {
	List<Doctor>drlist=drepo.findBySpecialization(sp);
	model.addAttribute("drlist", drlist);
	model.addAttribute("spelist", szrepo.findAll());
	
	return"Search";
	
}
}
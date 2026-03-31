package com.example.hello.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.Doctor;
import com.example.hello.repository.DoctorRepo;
import com.example.hello.repository.SpecializationRepo;


@Controller
public class DoctorController {
	@Autowired
	private DoctorRepo drepo;
	@Autowired
	private SpecializationRepo szrepo;
	@GetMapping("/Doctor")
	public String getdoc(Model model) {
		model.addAttribute("spelist", szrepo.findAll());
	
		return"Doctor";
		
		
	}
	@PostMapping("/Doctor")
	public String postdoc(@ModelAttribute Doctor doctor) {
		drepo.save(doctor);
		return"Doctor";
	}

	@GetMapping("/DoctorList")
	public String lidtdoc(Model model) {
		model.addAttribute("drlist", drepo.findAll());
		return "DoctorList";
		
	}
	@GetMapping("/delete/{id}")
	public String getdelete(@PathVariable int id,Doctor doctor) {
		drepo.deleteById(id);
		return"redirect:/DoctorList";
	}
	@GetMapping("/edit/{id}")
	public String getedit(@PathVariable int id,Model model) {
	model.addAttribute("spelist", szrepo.findAll());
	model.addAttribute("Dmodel", drepo.getById(id));
	return"DoctorEdit";
}
	@PostMapping("/update")
	public String getupdate(@ModelAttribute Doctor doctor,Model model) {
		drepo.save(doctor);
		return"redirect:/DoctorList";
	}
}

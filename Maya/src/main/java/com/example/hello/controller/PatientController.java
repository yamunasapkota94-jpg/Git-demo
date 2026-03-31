package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


import com.example.hello.model.Patient;
import com.example.hello.repository.DoctorRepo;
import com.example.hello.repository.PatientRepo;

@Controller
public class PatientController {
	@Autowired
	private PatientRepo prepo;
@Autowired
private DoctorRepo drepo;
	@GetMapping("/Patient")
	public String getpat(Model model) {
	model.addAttribute("drlist", drepo.findAll());
		return"Patient";
	}
	@PostMapping("/Patient")
	public String setpatient(@ModelAttribute Patient patient) {
		prepo.save(patient);
		return"Patient";
	}
	@GetMapping("/PatientList")
	public String listger(Model model) {
		model.addAttribute("Plist", prepo.findAll());
		return"PatientList";
	}
	@GetMapping("/patient/delete/{id}")
	public String deletelist(@PathVariable int id,Patient patient) {
		prepo.deleteById(id);
		return"redirect:/PatientList";
	}
	@GetMapping("/patient/edit/{id}")
	public String getedite(@PathVariable int id, Model model) {
	
		model.addAttribute("Pmodel", prepo.getById(id));
		model.addAttribute("drlist", drepo.findAll());
		
		return"PatientEdit";
	}
	@PostMapping("/patient/update")
	public String updatepat(@ModelAttribute Patient patient,Model model) {
		prepo.save(patient);
		return"redirect:/PatientList";
	}
}

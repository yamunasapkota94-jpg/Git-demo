package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hello.model.Appointment;
import com.example.hello.repository.AppointmentRepo;
import com.example.hello.repository.PatientRepo;

@Controller
public class AppointmentController {

	
		@Autowired
		private AppointmentRepo arepo;
		@Autowired
		private PatientRepo prepo;
		@GetMapping("/Appointment")
		public String getpat(Model model) {
			model.addAttribute("Plist", prepo.findAll());
			return"Appointment";
		}
		@PostMapping("/Appointment")
		public String setappoint(@ModelAttribute Appointment appointment) {
			arepo.save(appointment);
			return"Appointment";
		}
		@GetMapping("/AppointmentList")
		public String getappoint(Model model) {
			model.addAttribute("Alist", arepo.findAll());
			return "AppointmentList";
			
		}
		@GetMapping("/appointment/delete/{id}")
		public String deletelist(@PathVariable int id,Appointment appointment) {
			arepo.deleteById(id);
			return"redirect:/AppointmentList";
		}
		@GetMapping("/appointment/edit/{id}")
		public String getedite(@PathVariable int id, Model model) {
		
			model.addAttribute("Amodel", arepo.getById(id));
			model.addAttribute("Plist", prepo.findAll());
			
			return"AppointmentEdit";
		}
		@PostMapping("/appointment/update")
		public String updatepat(@ModelAttribute Appointment appointment,Model model) {
			arepo.save(appointment);
			return"redirect:/AppointmentList";
		}
	}



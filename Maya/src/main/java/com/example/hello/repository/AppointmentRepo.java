package com.example.hello.repository;





import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.model.Appointment;




public interface AppointmentRepo extends JpaRepository<Appointment,Integer> {
	
	

}

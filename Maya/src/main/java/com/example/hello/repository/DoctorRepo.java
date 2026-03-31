package com.example.hello.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.model.Doctor;
import com.example.hello.model.Specialization;


public interface DoctorRepo extends JpaRepository <Doctor,Integer> {

	List<Doctor> findBySpecialization(Specialization sp);
}

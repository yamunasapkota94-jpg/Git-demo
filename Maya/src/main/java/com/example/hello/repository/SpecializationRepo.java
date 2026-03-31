package com.example.hello.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hello.model.Specialization;

public interface SpecializationRepo extends JpaRepository<Specialization,Integer> {

}

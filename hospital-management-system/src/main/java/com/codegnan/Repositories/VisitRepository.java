package com.codegnan.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Doctor;
import com.codegnan.model.Patient;
import com.codegnan.model.Visit;


/*
 * This repository generates default CRUD operations for Visit entity
 */

@Repository
public interface VisitRepository extends JpaRepository<Visit, Integer>{

	public List<Visit> findAllByDoctor(Doctor doctor);
	
	public List<Visit> findAllByPatient(Patient patient);
}

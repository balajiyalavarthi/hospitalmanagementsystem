package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.InvalidVisitIdException;
import com.codegnan.model.Doctor;
import com.codegnan.model.Patient;
import com.codegnan.model.Visit;

public interface VisitService {

	public Visit SaveVisit(Visit visit);

	public List<Visit> findVisitsByPatient(Patient patient);
	
	public List<Visit> findVisitsByDoctor(Doctor doctor);

	public List<Visit> findAllVisits();

	public Visit findVisitById(Integer id) throws InvalidVisitIdException;

	public Visit updateVisit(Integer id, Visit visit) throws InvalidVisitIdException;

	public void deleteVisitById(Integer id) throws InvalidVisitIdException;
}

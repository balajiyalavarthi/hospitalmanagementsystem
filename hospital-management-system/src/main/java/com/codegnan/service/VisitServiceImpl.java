package com.codegnan.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.Repositories.VisitRepository;
import com.codegnan.exception.InvalidVisitIdException;
import com.codegnan.model.Doctor;
import com.codegnan.model.Patient;
import com.codegnan.model.Visit;


@Service
public class VisitServiceImpl implements VisitService{

	@Autowired
	private VisitRepository repo;
	
	private static final Logger log = LoggerFactory.getLogger(VisitServiceImpl.class);
	
	
	@Override
	public Visit SaveVisit(Visit visit) {
		log.info("Saving visitor details...");
		return repo.save(visit);
	}
	
	@Override
	public List<Visit> findVisitsByDoctor(Doctor doctor) {
		log.info("Fetching details of visits for doctor {}... "+doctor.getName());
		return repo.findAllByDoctor(doctor);
	}

	@Override
	public List<Visit> findVisitsByPatient(Patient patient) {
		log.info("Fetching details of visits for patient {} ..."+patient.getName());
		return repo.findAllByPatient(patient);
	}

	@Override
	public List<Visit> findAllVisits() {
		log.info("Fetching details of all visits...");
		return repo.findAll();
	}

	@Override
	public Visit findVisitById(Integer id) throws InvalidVisitIdException {
		log.info("Fetching details of visit with id {} "+id);
		return repo.findById(id).orElseThrow(() -> new InvalidVisitIdException("Visit with id "+id+" not found!"));
	}

	@Override
	public Visit updateVisit(Integer id, Visit visit) throws InvalidVisitIdException {
		log.info("Fetching details of visit with id {} to update"+id);
		
		Visit ExistedVisit = repo.findById(id).orElseThrow(() -> new InvalidVisitIdException("Visit with id "+id+" not found to update"));
		
		ExistedVisit.setDoctor(visit.getDoctor());
		ExistedVisit.setPatient(visit.getPatient());
		ExistedVisit.setDisease(visit.getDisease());
		ExistedVisit.setTemperature(visit.getTemperature());
		ExistedVisit.setBp(visit.getBp());
		ExistedVisit.setWeight(visit.getWeight());
		ExistedVisit.setModeOfPayment(visit.getModeOfPayment());
		
		log.info("visit with id {} updated successfully !"+ExistedVisit.getId());
		log.info("Updated details  Id{} , Patient {}, Doctor {}", id, ExistedVisit.getPatient().getName(), ExistedVisit.getDoctor());
		return repo.save(ExistedVisit);
	}

	@Override
	public void deleteVisitById(Integer id) throws InvalidVisitIdException {
		log.warn("Request recieved to delete details of Id {}"+id);
		Visit visit = findVisitById(id);
		log.info("Updated details  Id{} , Patient {}, Doctor {}", id, visit.getPatient().getName(), visit.getDoctor());
		repo.delete(visit);
		log.info("visit details deleted successfully!");
	}

	

}

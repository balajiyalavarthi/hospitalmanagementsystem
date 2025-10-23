package com.codegnan.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.Repositories.PatientRepository;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.model.Patient;

@Service
public class PatientServiceImpl implements PatientService {

	@Autowired
	private PatientRepository repo;

	// logger
	private static final Logger log = LoggerFactory.getLogger(PatientServiceImpl.class);

	/*
	 * Admit Patient into hospital using save method
	 */
	@Override
	public Patient admitPatient(Patient patient) {
		log.info("Saving patient with name {}" + patient.getName());
		return repo.save(patient);
	}

	@Override
	public Patient findPatientById(Integer id) throws InvalidPatientIdException {
		log.info("Fetching patient with id {} ..." + id);
		return repo.findById(id)
				.orElseThrow(() -> new InvalidPatientIdException("Patient with id " + id + " not found"));
	}

	@Override
	public List<Patient> viewAllPatients() {
		log.info("Fetching patients ...");
		return repo.findAll();
	}

	@Override
	public Patient updatePatient(Integer id, Patient patient) throws InvalidPatientIdException {
		
		log.info("Fetching patient with id {} to update "+id);
		Patient savedPatient = repo.findById(id)
				.orElseThrow(() -> new InvalidPatientIdException("Patient with id " + id + " not found to update"));
		
		savedPatient.setName(patient.getName());
		savedPatient.setGender(patient.getGender());
		savedPatient.setAge(patient.getAge());
		savedPatient.setEmail(patient.getEmail());
		savedPatient.setPhoneNumber(patient.getPhoneNumber());
		         
		
		log.info("patient with id {} updated successfully !"+id);
		return repo.save(savedPatient);
	}

	@Override
	public void deletePatient(Integer id) throws InvalidPatientIdException {
		log.warn("Request recieved to delete patient with id {} "+id);
		Patient patient = repo.findById(id).orElseThrow(() -> new InvalidPatientIdException("Patient not found with id "+id+" to delete"));
		
		log.info("Deleting patient details ");
		repo.delete(patient);
	}

}

package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.model.Patient;
import com.codegnan.model.Visit;
import com.codegnan.service.PatientService;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/patients/")
@CrossOrigin(origins ="*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class PatientController {
	
	
	private static final Logger log = LoggerFactory.getLogger(PatientController.class);
	
	@Autowired
	private PatientService patientService;
	@Autowired
	private VisitService visitService;
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Patient> searchPatient(@PathVariable int id) throws InvalidPatientIdException{
		Patient patient = patientService.findPatientById(id);
		log.info("Patient found with id {} ",id);
		return ResponseEntity.ok(patient);
	}
	
	@GetMapping("")
	public ResponseEntity<List<Patient>> viewAllPatients(){
		List<Patient> patients = patientService.viewAllPatients();
		log.info("Patients fetched successfully.");
		log.info("Total number of Patients : ",patients.size());
		return ResponseEntity.ok(patients);
	}
	
	@GetMapping("/{id}/visits")
	public ResponseEntity<List<Visit>> viewAllPatientVisits(@PathVariable int id) throws InvalidPatientIdException{
		log.info("Patient with id {} found successfully",id);
		Patient patient = patientService.findPatientById(id);
		log.info("Fetching all visits for {} ",patient.getName());
		List<Visit> patientvisits = visitService.findVisitsByPatient(patient);
		
		log.info("Patient visits fetched successfully !");
		log.info("Total number of visits : "+patientvisits.size());
		return ResponseEntity.ok(patientvisits);
	}
	
	
	@PostMapping("")
	public ResponseEntity<Patient> savePatient(@RequestBody Patient patient){
		Patient savedpatient = patientService.admitPatient(patient);
		log.info("Patient saved successfully!");
		return ResponseEntity.ok(savedpatient);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Patient> updatePatient(@PathVariable int id,@RequestBody Patient patient) throws InvalidPatientIdException{
		Patient updatedpatient = patientService.updatePatient(id, patient);
		log.info("Patient updated sucessfully");
		return ResponseEntity.ok(updatedpatient);
		
	}
	
//	@PutMapping("/{id}")
//	public ResponseEntity<Patient> updatePatient(@PathVariable int id, @RequestBody Patient patient) throws InvalidPatientIdException{
//		// FIXED: Removed ID validation check - not needed as we're using path variable
//		log.info("Updating patient with id {}", id);
//		Patient updatedpatient = patientService.updatePatient(id, patient);
//		log.info("Patient updated successfully");
//		return ResponseEntity.ok(updatedpatient);
//	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletePatient(@PathVariable int id) throws InvalidPatientIdException{
		log.warn("Deleting patient with id {}",id);
		patientService.deletePatient(id);
		return ResponseEntity.noContent().build();
	}
	
	
	

}

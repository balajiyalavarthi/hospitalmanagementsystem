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

import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.model.Doctor;
import com.codegnan.model.Visit;
import com.codegnan.service.DoctorService;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/doctors/")
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
		RequestMethod.DELETE })

public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	@Autowired
	private VisitService visitService;

	private static final Logger log = LoggerFactory.getLogger(DoctorController.class);
	
	
	@GetMapping("")
	public ResponseEntity<List<Doctor>> getAllDoctors(){
		
		log.info("Doctors details Fethched Successfully");
		return ResponseEntity.ok(doctorService.viewAllDoctors());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Doctor> getDoctorById(@PathVariable Integer id)throws InvalidDoctorIdException{
		
		log.info("Doctor details fetched successfully : Id {}",id);
		return ResponseEntity.ok(doctorService.findDoctorById(id));	
	}
	
	
	@GetMapping("/{id}/visits")
	public ResponseEntity<List<Visit>> getVisitsByDoctor(@PathVariable int id)throws InvalidDoctorIdException{
		
		Doctor doctor = doctorService.findDoctorById(id);
		
		List<Visit> doctorVisits = visitService.findVisitsByDoctor(doctor);
		log.info("Total visits retrieved for doctor {} : {}",doctor.getName(), doctorVisits.size());
		return ResponseEntity.ok(doctorVisits);                                           
	}
	
	
	@PostMapping("")
	public ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor doctor){
		Doctor hiredDoctor = doctorService.hireDoctor(doctor);
		log.info("Doctor {} saved successfully ! with id {} ",hiredDoctor.getName(), hiredDoctor.getId());
		return ResponseEntity.ok(hiredDoctor);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Doctor> updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) throws InvalidDoctorIdException{
	    log.info("Updating Doctor with id {} ", id);
	    
	    Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
	    
	    log.info("Doctor updated successfully with id {}", updatedDoctor.getId());
	    return ResponseEntity.ok(updatedDoctor);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDoctor(@PathVariable int id) throws InvalidDoctorIdException{
		doctorService.deleteDoctorById(id);
		return ResponseEntity.noContent().build();
	}
							
}

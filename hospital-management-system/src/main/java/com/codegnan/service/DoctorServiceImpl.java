package com.codegnan.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.Repositories.DoctorRepository;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.model.Doctor;

@Service
public class DoctorServiceImpl implements DoctorService {

	//DoctorRepository instance
	@Autowired
	private DoctorRepository repo;

	//Logger statement
	private static final Logger log = LoggerFactory.getLogger(DoctorServiceImpl.class);

	//save doctor
	@Override
	public Doctor hireDoctor(Doctor doctor) {
		log.info("Saving Doctor details...");
		return repo.save(doctor);
	}
	
	//FindById
	@Override
	public Doctor findDoctorById(Integer id) throws InvalidDoctorIdException {
		log.info("searching for doctor with id {}" + id);
		return repo.findById(id).orElseThrow(() -> new InvalidDoctorIdException("Doctor not found with id " + id));
	}

	//update
	@Override
	public Doctor updateDoctor(Integer id, Doctor doctor) throws InvalidDoctorIdException {
		
		Doctor savedDoctor = repo.findById(id)
				.orElseThrow(() -> new InvalidDoctorIdException("Doctor with id" + id + " not found to update"));
		
		log.info("{} update your details..."+doctor.getName() );
		savedDoctor.setName(doctor.getName());
		savedDoctor.setGender(doctor.getGender());
		savedDoctor.setPhoneNumber(doctor.getPhoneNumber());
		savedDoctor.setEmail(doctor.getEmail());
		savedDoctor.setSpecilization(doctor.getSpecilization());
		savedDoctor.setSalary(doctor.getSalary());
		savedDoctor.setQualification(doctor.getQualification());
		
		repo.save(savedDoctor);
		log.info("Successfully updated details of {}!"+savedDoctor.getId());
		return savedDoctor;
	}

	
	//findAll
	@Override
	public List<Doctor> viewAllDoctors() {
		log.info("Fetching all Doctors ...");
		return repo.findAll();
	}

	//Delete
	@Override
	public void deleteDoctorById(Integer id) throws InvalidDoctorIdException {
		log.warn("Request recieved to delete doctor with id {} "+id);
		log.info("searching for doctor with id {} to delete" + id);
		Doctor DbDoctor = repo.findById(id).orElseThrow(() -> new InvalidDoctorIdException("Doctor not found with id " + id));
		repo.delete(DbDoctor);
		log.info("Deleted successfully !");
	}

}

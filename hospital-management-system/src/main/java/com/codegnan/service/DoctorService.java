package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.model.Doctor;

public interface DoctorService {

	/* hires a new doctor and save the doctor details in Database
	 * @Param : Doctor details in the form of object
	 * @Return : returns the saved doctor
	 */
	public Doctor hireDoctor(Doctor doctor);
	 /* To search doctors in Database
	  * @Param : id of the doctor to find
	  * @Exception throws InvalidDoctorIdException if id is invalid.
	  */
	public Doctor findDoctorById(Integer id) throws InvalidDoctorIdException;
	/* To update a doctor in Database
	 * @Param : id of the doctor to update and doctor details to update in the form of object
	 * @Return : Updated doctor
	 * @Exception : throws InvalidDoctorIdException if id is invalid
	 */
	public Doctor updateDoctor(Integer id, Doctor doctor) throws InvalidDoctorIdException;
	/* displays all doctors details
	 * @Param : -
	 * @Return : list of doctors in Database
	 */
	public List<Doctor> viewAllDoctors();
	/*
	 * deletes a doctor based on id
	 * @Param : id of the doctor to delete
	 * @Return : void
	 */
	public void deleteDoctorById(Integer id) throws InvalidDoctorIdException;
}

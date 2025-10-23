package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.model.Patient;

public interface PatientService {

	public Patient admitPatient(Patient patient);

	public Patient findPatientById(Integer id) throws InvalidPatientIdException;

	public List<Patient> viewAllPatients();

	public Patient updatePatient(Integer id, Patient patient) throws InvalidPatientIdException;

	public void deletePatient(Integer id) throws InvalidPatientIdException;
}

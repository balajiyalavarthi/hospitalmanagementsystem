package com.codegnan.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Patient;


/*
 * This repo generates default crud operations for Patient entity
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{

}

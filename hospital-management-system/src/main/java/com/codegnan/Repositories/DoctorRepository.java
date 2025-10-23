package com.codegnan.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Doctor;

/*
 * This repo generates default crud operations for Doctor entity
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer>{

}

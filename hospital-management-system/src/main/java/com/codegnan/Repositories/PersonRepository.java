package com.codegnan.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Person;


/*
 * This repo generates default crud operations for Person entity
 */

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer>{

}
